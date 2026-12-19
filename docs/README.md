# Проходная. Защита команды № 2

**18 декабря 2026 года**　[Презентация PDF](presentation.pdf) · [Речь по слайдам](presentation-speech.md) · [Печать по ролям](reports/09.pdf) · [Демонстрация](demo-scenario.md) · [Акт закрытия](lr15-16-final-report.md#act)

[Алан](#r1) · [Мирослав](#r2) · [Илья](#r3) · [Кирилл](#r4) · [Марк](#r5) · [Дмитрий](#r6)

## Общий допуск

- [Спринт 7–18 декабря в Ганте](screenshots/final/gantt-5-2-3.png). Регресс 5.1.6 предшествует сценарию 5.2.3 и репетиции 5.2.4. [План по операциям](work-plan.csv) · [Рабочая доска GitHub](https://github.com/orgs/druni-bratani/projects/1/views/8) · [Календарь до защиты](lr15-16-final-report.md#dates).
- Для живого показа нужны привязанный киоск, камера, действующий сервер и два тестовых профиля. [Подготовка стенда](stand-setup.md) · [Маршрут Ильи на 3:40](demo-scenario.md) · [Учебная песочница](https://digital-hustle.github.io/proxodnaya-sandbox/). Песочница хранит данные в браузере. Доступность полного контура проверяют перед показом.
- [Гант](gantt.html), [канбан](kanban.html), [слайды](presentation.html) и [резервный показ](demo.html) работают после скачивания. В презентации используйте стрелки, Home и End.

## Лабораторные работы 1–16

[Все лабораторные в одном PDF](reports/all-labs.pdf)

| ЛР | Отчёт в Markdown | Связанные материалы |
|---|---|---|
| 1 | [Команда и организация работы](team.md) | [Устав](charter.md) |
| 2 | [Устав и критерии успеха](charter.md) | [Требования](requirements.md) |
| 3 | [Заинтересованные стороны](stakeholders.md) | [Каналы связи](team.md) |
| 4 | [Структура работ и роли](wbs.md) | [Календарь](schedule.md) |
| 5 | [Трёхточечные оценки PERT](pert-estimates.md) | [Переход к ЛР 9](lr9-evm-report.md#example) |
| 6 | [Сроки и критический путь](schedule.md) | [Рабочий план](work-plan.xlsx) · [Гант](gantt.html) |
| 7 | [Матрица ответственности RACI](raci.md) | [Состав команды](team.md) |
| 8 | [Реестр рисков](risks-registry.md) | [12 мер и проверок](risk-actions.md) |
| 9 | [Метод освоенного объёма](lr9-evm-report.md) | [Таблица KPI](lr9-evm-report.md#kpi) · [Excel](lr9-evm.xlsx) |
| 10–14 | [Оперативное управление](lr10-14-ops-report.md) | [Встречи](daily.md) · [Доска](kanban.html) |
| 15–16 | [Итоги спринта и закрытие проекта](lr15-16-final-report.md) | [Личный вклад](trace.md) · [Приёмка M3](m3-acceptance.md) |


## Подтверждения по бланку № 3

В каждой строке указаны плановая операция, карточка и конкретный результат. Часы в Ганте описывают план. Пакетные публикации в Git не дают дневную выработку команды.

<a name="r1"></a>

### 1. Алан Бедоев, PM и QA

[Слайды 1–4 и речь](presentation-speech.md#s1) · [Устав](charter.md) · [Гант](screenshots/g3.png) · [Плановый остаток](screenshots/burn18.png) · [Скорость](screenshots/final/velocity.png)

[5.2.3, 14 декабря](screenshots/final/gantt-5-2-3.png) → [#110](https://github.com/druni-bratani/proxodnaya/issues/110) → [сценарий в /docs](demo-scenario.md) · [коммит Алана](https://github.com/druni-bratani/proxodnaya/commit/ef63a30).

**О1.** Сроки других сдач совпали с регрессом. Алан взял проверку на себя. [Резерв 1.2.6.5](risk-actions.md) и [протокол 5.1.6 от 10 декабря](m3-acceptance.md) подтверждают, что команда уложилась в срок M3 до 13 декабря.

[На 4 декабря](lr9-evm-report.md#kpi) SPI = 354,45 / 364,25 ≈ 0,973, CPI = 354,45 / 362,50 ≈ 0,978. Первое отношение сравнивает освоенный объём с планом, второе с затратами. [Связь с ЛР 5](lr9-evm-report.md#example). План спринта равен 31 + 18 = 49 чел.-ч. В GitHub закрыты все 11 карточек двух пакетов.

| Пакет | Закрытые карточки | План |
|---|---|---|
| 5.1. Проверки и выпуск | [#101](https://github.com/druni-bratani/proxodnaya/issues/101) [#102](https://github.com/druni-bratani/proxodnaya/issues/102) [#103](https://github.com/druni-bratani/proxodnaya/issues/103) [#104](https://github.com/druni-bratani/proxodnaya/issues/104) [#105](https://github.com/druni-bratani/proxodnaya/issues/105) [#106](https://github.com/druni-bratani/proxodnaya/issues/106) [#107](https://github.com/druni-bratani/proxodnaya/issues/107) | 31 ч |
| 5.2. Документы и показ | [#108](https://github.com/druni-bratani/proxodnaya/issues/108) [#109](https://github.com/druni-bratani/proxodnaya/issues/109) [#110](https://github.com/druni-bratani/proxodnaya/issues/110) [#111](https://github.com/druni-bratani/proxodnaya/issues/111) | 18 ч |

[Акт M4](lr15-16-final-report.md#act) и [#165](https://github.com/druni-bratani/proxodnaya/issues/165) остаются на этапе защиты до решения преподавателя.

<a name="r2"></a>

### 2. Мирослав Лавров, ведущий разработчик ML и фронтенда

[Слайды 5–6 и речь](presentation-speech.md#s5) · [Git Contributors](screenshots/git3.png) · [Полный снимок](screenshots/final/contributors.png) · [Состав команды](team.md)

[5.1.4, 7–8 декабря](screenshots/final/gantt-5-1-4.png) → [#104](https://github.com/druni-bratani/proxodnaya/issues/104) → [PR #135](https://github.com/druni-bratani/proxodnaya/pull/135) · [авторский коммит](https://github.com/druni-bratani/proxodnaya/commit/4687ae8) · [замер 60 проходов](passage-latency-report.md).

**Т1.** При боковом освещении росли ложные отказы. [Настройка 4.3-ML.2.2 и проверка 4.3.4](risk-actions.md) дали [4 ложных отказа из 48, или 8,3 %](cv-quality-report.md), при лимите 10 %. Это отдельная выборка от замера задержки.

[Стек](architecture.md) · [Контракт Java и Python](java-cv-contract.md) · [ADR-003 в ЛР 13](lr10-14-ops-report.md#lr13). Сервер фильтрует события до разбиения на страницы. [Уроки LL-03 и LL-04](lr15-16-final-report.md#lessons) касаются сквозной проверки и одинаковых версий окружения.

<a name="r3"></a>

### 3. Илья Антоненко, QA и бэкенд

[Слайды 7–9 и речь](presentation-speech.md#s7) · [Критерии готовности и приёмка](lr15-16-final-report.md#accept) · [Проверка панели](lr10-14-ops-report.md#lr12) · [Живой показ](demo-scenario.md)

[5.1.2, 7–8 декабря](screenshots/final/gantt-5-1-2.png) → [#102](https://github.com/druni-bratani/proxodnaya/issues/102) → [протокол интеграции](integration-check-report.md) · [авторский коммит](https://github.com/druni-bratani/proxodnaya/commit/6f8912d).

**Т4.** При переходе через полночь на экране исчезала пометка ночной смены. [Проверка 4.5.5](timesheet-control-check.md) · [#138](https://github.com/druni-bratani/proxodnaya/issues/138) · [исправление](https://github.com/druni-bratani/proxodnaya/commit/2a2e60c) · [PR #140](https://github.com/druni-bratani/proxodnaya/pull/140) · [два контрольных расчёта FR-06](acceptance-map.md#fr-06).

| Закрытый дефект RC | Исправление и повторная проверка |
|---|---|
| [#136, сценарий живости](https://github.com/druni-bratani/proxodnaya/issues/136) | [PR #140](https://github.com/druni-bratani/proxodnaya/pull/140) и [контракт](integration-check-report.md) |
| [#137, панель при обрыве связи](https://github.com/druni-bratani/proxodnaya/issues/137) | [PR #133](https://github.com/druni-bratani/proxodnaya/pull/133) и [регресс](m3-acceptance.md) |
| [#138, ночная смена](https://github.com/druni-bratani/proxodnaya/issues/138) | [PR #140](https://github.com/druni-bratani/proxodnaya/pull/140) и проверка isOvernight |
| [#139, сброс экрана](https://github.com/druni-bratani/proxodnaya/issues/139) | [PR #140](https://github.com/druni-bratani/proxodnaya/pull/140) и проверка границ holdMs |

[Замечания к панели от 15 декабря](lr10-14-ops-report.md#lr12) относятся к отдельному локальному примеру. Два серьёзных дефекта препятствуют его приёмке.

<a name="r4"></a>

### 4. Кирилл Попов, бэкенд и DevOps

[Слайды 10–11 и речь](presentation-speech.md#s10) · [Лимиты 4 и 3](lr10-14-ops-report.md#lr11) · [Встреча 9 декабря](daily.md) · [Start, Stop, Continue](lr15-16-final-report.md#lessons)

[5.1.5, 9–10 декабря](screenshots/final/gantt-5-1-5.png) → [#105](https://github.com/druni-bratani/proxodnaya/issues/105) → [PR #135](https://github.com/druni-bratani/proxodnaya/pull/135) · [коммит Кирилла](https://github.com/druni-bratani/proxodnaya/commit/af8f03b) · [состав RC-0.3](release-candidate-03.md).

**Т2.** Ошибка в [контракте](java-cv-contract.md) проявилась до выпуска. Прогон 5.1.2 обнаружил пропуск сценария живости. Команда исправила [#136](https://github.com/druni-bratani/proxodnaya/issues/136) в [PR #140](https://github.com/druni-bratani/proxodnaya/pull/140) и предотвратила выпуск с этой ошибкой. [Скриншот в отчёте](lr15-16-final-report.md#bug136).

<a name="r5"></a>

### 5. Марк Грановский, фронтенд

[Слайды 12–13 и речь](presentation-speech.md#s12) · [Снимок заявки](screenshots/cr3.png) · [Решение комитета](lr10-14-ops-report.md#lr14) · [Три правила](lr15-16-final-report.md#lessons)

[Гант, ЛР-10, 7–12 декабря](work-plan.csv) → [две карточки CR-01](screenshots/board3.png) → [коммит общего отчёта](https://github.com/druni-bratani/proxodnaya/commit/090891e). Марк подал запрос 9 декабря, Алан внёс его в Git. Операция 4.6.3 закончилась по плану 6 декабря. [Коммит Марка по киоску](https://github.com/druni-bratani/proxodnaya/commit/5ef1cd4) относится к другой задаче. Отдельного личного коммита Марка за финальный спринт в истории не нашли.

**Т3.** Для проверки бликов нужно повторное считывание под другим углом. [Мера 4.4.1 и проверка 4.4.5](risk-actions.md) · [план репетиции](rehearsal-report.md). [Исправление #139](https://github.com/druni-bratani/proxodnaya/issues/139) касается сброса экрана. Результат проверки при ярком свете требует подтверждения.

<a name="r6"></a>

### 6. Дмитрий Квитко, аналитик и QA интерфейсов

[Слайды 14–16 и речь](presentation-speech.md#s14) · [Реестр LL-01–04](lr15-16-final-report.md#lessons) · [Итог изменения CR-01](lr10-14-ops-report.md#lr14)

[5.2.1, 14 декабря](screenshots/final/gantt-5-2-1.png) → [#108](https://github.com/druni-bratani/proxodnaya/issues/108) → [инструкции для трёх ролей](user-instructions.md) · [авторский коммит](https://github.com/druni-bratani/proxodnaya/commit/1bd957b).

**О3.** После возврата работ из-за формулировок команда связала требования с критериями и протоколами. [Мера 1.1.4 и проверка 3.1.4](risk-actions.md) · [Матрица приёмки](acceptance-map.md). Для [FR-07](acceptance-map.md#fr-07) нужно проверить выбор сотрудника и сброс. До этого [QA46-02](screenshots/qa46-02.png) остаётся открытым.
