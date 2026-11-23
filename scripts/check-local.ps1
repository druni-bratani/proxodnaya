[CmdletBinding()]
param()

$ErrorActionPreference = 'Stop'
$PSNativeCommandUseErrorActionPreference = $true

$repoRoot = Split-Path -Parent $PSScriptRoot
$runId = [guid]::NewGuid().ToString('N').Substring(0, 10)
$postgresName = "proxodnaya-check-$runId"
$report = Join-Path ([IO.Path]::GetTempPath()) "$postgresName-pytest.xml"
$requiredCommands = 'docker', 'java', 'uv', 'node'

foreach ($command in $requiredCommands) {
    if (-not (Get-Command $command -ErrorAction SilentlyContinue)) {
        throw "Не найдена команда $command."
    }
}

$containerStarted = $false
Push-Location $repoRoot
try {
    docker run -d --rm --name $postgresName -p '127.0.0.1::5432' `
        -e POSTGRES_DB=people -e POSTGRES_PASSWORD=postgres postgres:16-alpine | Out-Null
    $containerStarted = $true
    $connection = docker port $postgresName '5432/tcp'
    $env:DB_HOST = '127.0.0.1'
    $env:DB_PORT = $connection.Split(':')[-1]
    $env:DB_ADMIN_USER = 'postgres'
    $env:DB_ADMIN_PASSWORD = 'postgres'

    $ready = $false
    for ($attempt = 0; $attempt -lt 30; $attempt++) {
        $PSNativeCommandUseErrorActionPreference = $false
        docker exec $postgresName pg_isready -h 127.0.0.1 -U postgres -d people | Out-Null
        $ready = $LASTEXITCODE -eq 0
        $PSNativeCommandUseErrorActionPreference = $true
        if ($ready) {
            break
        }
        Start-Sleep -Seconds 1
    }
    if (-not $ready) {
        throw 'Изолированный PostgreSQL не запустился.'
    }

    Write-Host 'Java: миграции, сборка, интеграционные тесты'
    Push-Location services
    try {
        if ($IsWindows) {
            & .\gradlew.bat :people:update :people:check --console=plain
        } else {
            & ./gradlew :people:update :people:check --console=plain
        }
    } finally {
        Pop-Location
    }

    Write-Host 'Python: анализ кода, CV-модели, тесты и PostgreSQL'
    Push-Location services/face
    try {
        uv sync --locked --python 3.12
        uv run --locked ruff check .
        uv run --locked ruff format --check .
        uv run --locked mypy src
        uv run --locked python -m face.infra.fetch .models
        uv run --locked pytest -q -rs "--junitxml=$report"
        $suites = ([xml](Get-Content -LiteralPath $report -Raw)).testsuites.testsuite
        if (-not $suites -or ($suites | Where-Object { [int]$_.skipped -gt 0 })) {
            throw 'Прогон CV неполный: проверьте PostgreSQL, сетевой доступ и тестовые образцы.'
        }
    } finally {
        Pop-Location
    }

    Write-Host 'Форма: синтаксис и сценарии валидации'
    node --check frontend/dev/worker-access/screen.mjs
    node --test frontend/dev/worker-access/rules.test.mjs
    Write-Host 'Локальные проверки комплекта прошли.'
} finally {
    Pop-Location
    if ($containerStarted) {
        docker stop $postgresName | Out-Null
    }
    if (Test-Path -LiteralPath $report) {
        Remove-Item -LiteralPath $report
    }
}
