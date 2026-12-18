# Проходная

Учебный проект «ИИ-турникет» для контроля доступа и учёта рабочего времени на строительной площадке. Рабочий показывает QR-пропуск на телефоне. Киоск считывает его и проверяет лицо. Сервер проверяет допуск и правила смены, принимает решение и записывает его в журнал. Администратор видит присутствующих, управляет допусками и проверяет учёт времени.

## Защита

[Портфолио ЛР1–16](docs/labs-map.md) · [Слайды](docs/presentation.pdf) · [Речь](docs/presentation-speech.md) · [Гант](https://gant.bratancorp.online/) · [Канбан](https://gant.bratancorp.online/kanban.html) · [Финальный спринт GitHub](https://github.com/orgs/druni-bratani/projects/1/views/8) · [Учебный показ](https://gant.bratancorp.online/demo.html)

[Приёмка по требованиям](docs/acceptance-map.md) · [ЛР 9 · EVM](docs/lr9-evm-report.md) · [ЛР 10–14 · оперативное управление](docs/lr10-14-ops-report.md) · [ЛР 15–16 · итоги](docs/lr15-16-final-report.md) · [Расчёты и графики](docs/lr9-evm.xlsx) · [Базовый план](docs/baseline.xlsx) · [Рабочий план](docs/work-plan.xlsx) · [Бэклог](docs/project-backlog.xlsx)

**План проекта:** 9 ноября — 20 декабря 2026 года. Целевой срез материалов на 18 декабря. Даты в плане базовые, фактическое выполнение отмечается после проверки результата.

| Задача читателя | Документ |
|---|---|
| Понять цель, границы MVP и критерии успеха | [Устав проекта](docs/charter.md) |
| Узнать, кто за что отвечает и как согласовывать изменения | [Командный устав и коммуникации](docs/team.md) |
| Посмотреть декомпозицию, ответственных, сроки и вехи | [ИСР, диаграмма Ганта и критический путь](docs/schedule.md) |
| Проверить сценарии, функциональные требования и критерии приёмки | [Требования](docs/requirements.md) |
| Понять устройство системы и выбор стека | [Архитектура](docs/architecture.md) |
| Согласовать интерфейсы backend, фронтенда, киоска и CV | [Контракты интеграции](docs/contracts.md) |
| Оценить риски и подготовку ML-модели | [Реестр рисков и план CV](docs/risks-cv.md) |
| Реестр рисков проекта, матрица 5×5 и план реагирования ТОП-5 | [Реестр рисков](docs/risks-registry.md) |
| Развернуть и вести доску проекта | [GitHub Projects](docs/github-project.md) |
| Подготовить показ преподавателю | [Гайд по защите](docs/defense.md) |
| Найти артефакты конкретной лабораторной (ЛР1–ЛР16) | [Карта лабораторных работ](docs/labs-map.md) |
| Итоговый отчёт и акт закрытия проекта (ЛР15–16) | [Итоговый отчёт](docs/lr15-16-final-report.md) |
| Презентация защиты и текст доклада | [presentation.pdf](docs/presentation.pdf) · [текст доклада](docs/presentation-speech.md) |

[Канбан](https://github.com/orgs/druni-bratani/projects/1/views/2) · [Календарь](https://github.com/orgs/druni-bratani/projects/1/views/3) · [ИСР](https://github.com/orgs/druni-bratani/projects/1/views/6) · [Вехи](https://github.com/orgs/druni-bratani/projects/1/views/5)

Для первого просмотра проекта достаточно устава, календаря и сценария защиты. Для командной работы откройте соответствующий пакет ИСР и связанное требование.

[Интерактивный план по операциям](https://gant.bratancorp.online/) · [Доска команды](https://github.com/orgs/druni-bratani/projects/1/views/7) · [Техническая декомпозиция](docs/wbs.md)

## Локальная проверка

Из корня репозитория запустите `pwsh -NoProfile -File scripts/check-local.ps1`. Нужны PowerShell 7, Java 21, Docker, uv и Node.js. Команда запускает проверки Java, CV и тестовой формы.

Результаты серверных проверок и оставшиеся сценарии описаны в [протоколе приёмки](docs/worker-access-acceptance.md).
