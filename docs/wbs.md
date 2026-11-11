# Иерархическая структура работ

План разложен от раздела ИСР через **суммарную работу** до отдельной операции. Суммарная полоса охватывает начало первой и финиш последней дочерней операции. Её часы суммируют оценки всех исполнителей, поэтому полоса и человеко-часы показывают разные величины.

[Интерактивный Гант](https://proxodnaya-gantt.comfytamarind2.chatgpt.site/) · [Доска команды](https://github.com/orgs/druni-bratani/projects/1/views/7) · [Реестр операций](work-plan.csv) · [Вехи и базовый календарь](schedule.md)

## Оценки и контроль сроков

- **18 суммарных работ, 84 операции, 421 человеко-час и 135 передач результата.** У операции один ответственный, свой старт, финиш, измеримая сдача и связи со входами.
- Рабочее окно для расчёта — 10:00–16:00 МСК, до 6 часов на исполнителя в календарный день. Для учебной оценки доступны и выходные. 2 часа — короткая операция, 12 часов — два расчётных дня, 18 часов — три. Часы и доступность команды требуют согласования.
- Старт операции сдвигается до готовности всех её входов. Если исполнитель занят, учитывается его очередь. План проверен на пересечения по исполнителям и превышение окон суммарных работ.
- Резерв — рабочие часы, на которые операция может сдвинуться при текущей очереди и зависимостях, прежде чем будет нарушен дедлайн её пакета или зависимой работы. Для защиты задано окно 20.12.2026. Часы выступления внутри дня расчётные.

## Как передача результата запускает параллельные работы

Квитко Дмитрий завершает [4.1.1](https://github.com/druni-bratani/proxodnaya/issues/68) **23.11 в 13:00** и передаёт справочник полей и правил допуска. С этого часа одновременно стартуют три операции. Антоненко Илья делает хранение и CRUD ([4.1.2](https://github.com/druni-bratani/proxodnaya/issues/69), 10 ч), Попов Кирилл — проверку прав ([4.1.3](https://github.com/druni-bratani/proxodnaya/issues/70), 8 ч), Грановский Марк — интерфейс по контракту на заглушках ([4.1.4](https://github.com/druni-bratani/proxodnaya/issues/71), 10 ч). Бедоев Алан начинает интеграционную проверку ([4.1.5](https://github.com/druni-bratani/proxodnaya/issues/72)) **25.11 в 11:00**, когда доступны все три результата.

Эта развилка требует 28 человеко-часов. При заданных исполнителях она занимает 10 рабочих часов календаря, что на 18 часов меньше последовательного варианта из тех же операций. Для перехода к проверке нужны все три результата.

В аналитике Квитко передаёт роли и полномочия ([3.1.1](https://github.com/druni-bratani/proxodnaya/issues/57)) Антоненко для правил смен ([3.1.3](https://github.com/druni-bratani/proxodnaya/issues/59)) и Лаврову для требований CV ([3.1.5](https://github.com/druni-bratani/proxodnaya/issues/61)). Пока они работают, Квитко разрабатывает пользовательские сценарии ([3.1.2](https://github.com/druni-bratani/proxodnaya/issues/58)). Приёмочные сценарии ([3.1.4](https://github.com/druni-bratani/proxodnaya/issues/60)) опираются на правила смен и результат сценарного описания. Зафиксированный контракт [3.2.5](https://github.com/druni-bratani/proxodnaya/issues/67) затем становится входом для разработки.

## Критическая цепочка и малый резерв

Самая поздняя подготовка в текущей раскладке заканчивается **15.12 16:00 МСК**. Её определяет цепочка [5.2.1](https://github.com/druni-bratani/proxodnaya/issues/108) → [5.2.4](https://github.com/druni-bratani/proxodnaya/issues/111) → [1.3.1](https://github.com/druni-bratani/proxodnaya/issues/37). Переход из репетиции в ретроспективу связан с очередью Бедоева Алана. На странице каждой операции очередь показана отдельно от передачи артефакта.

Фиксированная дата защиты — **20 декабря**. Резерв пакетов проверяется и на более ранние вехи. Например, у операции [4.3-ML.2](https://github.com/druni-bratani/proxodnaya/issues/79) запланировано 18 часов и остался 1 час запаса до дедлайна связанной работы. Суммарный CPM базового календаря доступен отдельно в [расписании](schedule.md).

## Операции по пакетам

Время указано в МСК. В столбце «Входы» перечислены предшественники по правилу «финиш → старт». В столбце «Результат» указан артефакт или проверяемый итог, который получает следующая работа.

### 1.1 Инициация и планирование

Владелец пакета — Бедоев Алан. Плановое окно 2026-11-09 — 2026-11-15, 14 чел.-ч.

| Код | Операция | Исполнитель | Часы | Старт | Финиш | Входы | Результат | Резерв, ч |
|---|---|---|---:|---|---|---|---|---:|
| [1.1.1](https://github.com/druni-bratani/proxodnaya/issues/28) | Составить устав и критерии защиты | Бедоев Алан | 4 | 09.11 10:00 | 09.11 14:00 | — | Цель, ограничения, риск и критерии успеха в уставе проекта. | 32 |
| [1.1.2](https://github.com/druni-bratani/proxodnaya/issues/29) | Собрать границы MVP и матрицу владельцев | Квитко Дмитрий | 4 | 09.11 10:00 | 09.11 14:00 | — | Список сценариев MVP с владельцами и явными исключениями. | 31 |
| [1.1.3](https://github.com/druni-bratani/proxodnaya/issues/30) | Свести ИСР, оценки и вехи | Бедоев Алан | 4 | 09.11 14:00 | 10.11 12:00 | [1.1.1](https://github.com/druni-bratani/proxodnaya/issues/28), [1.1.2](https://github.com/druni-bratani/proxodnaya/issues/29) | Пакеты, зависимости и контрольные точки в реестре плана. | 32 |
| [1.1.4](https://github.com/druni-bratani/proxodnaya/issues/31) | Сверить план с критериями защиты | Квитко Дмитрий | 2 | 10.11 12:00 | 10.11 14:00 | [1.1.3](https://github.com/druni-bratani/proxodnaya/issues/30) | Проверенная комплектность артефактов к M1. | 32 |

### 1.2 Управление выполнением работ

Владелец пакета — Бедоев Алан. Плановое окно 2026-11-09 — 2026-12-20, 11 чел.-ч.

| Код | Операция | Исполнитель | Часы | Старт | Финиш | Входы | Результат | Резерв, ч |
|---|---|---|---:|---|---|---|---|---:|
| [1.2.1](https://github.com/druni-bratani/proxodnaya/issues/32) | Настроить ритм статусов и правило эскалации | Бедоев Алан | 2 | 11.11 11:00 | 11.11 13:00 | [1.1.1](https://github.com/druni-bratani/proxodnaya/issues/28) | Шаблон статуса и порядок эскалации блокировок. | 91 |
| [1.2.2](https://github.com/druni-bratani/proxodnaya/issues/33) | Определить учёт трудозатрат | Квитко Дмитрий | 2 | 12.11 15:00 | 13.11 11:00 | [1.1.2](https://github.com/druni-bratani/proxodnaya/issues/29) | Раздельные поля плановых и фактических часов на доске. | 51 |
| [1.2.3](https://github.com/druni-bratani/proxodnaya/issues/34) | Завести реестр рисков CV и интеграции | Бедоев Алан | 3 | 10.11 14:00 | 11.11 11:00 | [1.1.1](https://github.com/druni-bratani/proxodnaya/issues/28) | Риск, владелец, сигнал и действие по каждому сценарию. | 91 |
| [1.2.4](https://github.com/druni-bratani/proxodnaya/issues/35) | Подготовить шаблон PV EV AC | Бедоев Алан | 2 | 13.11 11:00 | 13.11 13:00 | [1.1.4](https://github.com/druni-bratani/proxodnaya/issues/31), [1.2.2](https://github.com/druni-bratani/proxodnaya/issues/33) | Таблица контрольного среза с формулами и правилами оценки. | 81 |
| [1.2.5](https://github.com/druni-bratani/proxodnaya/issues/36) | Описать процедуру изменения требований | Квитко Дмитрий | 2 | 13.11 11:00 | 13.11 13:00 | [1.1.4](https://github.com/druni-bratani/proxodnaya/issues/31) | Шаблон запроса с влиянием на срок, объём и ответственного. | 51 |

### 1.3 Закрытие проекта

Владелец пакета — Бедоев Алан. Плановое окно 2026-12-14 — 2026-12-20, 7 чел.-ч.

| Код | Операция | Исполнитель | Часы | Старт | Финиш | Входы | Результат | Резерв, ч |
|---|---|---|---:|---|---|---|---|---:|
| [1.3.1](https://github.com/druni-bratani/proxodnaya/issues/37) | Провести ретроспективу интеграции | Бедоев Алан | 3 | 15.12 13:00 | 15.12 16:00 | [5.1.6](https://github.com/druni-bratani/proxodnaya/issues/106) | Протокол с причинами отклонений и дальнейшими действиями. | 26 |
| [1.3.2](https://github.com/druni-bratani/proxodnaya/issues/38) | Свести итоговые материалы и провести защиту | Бедоев Алан | 4 | 20.12 12:00 | 20.12 16:00 | [1.3.1](https://github.com/druni-bratani/proxodnaya/issues/37), [5.2.4](https://github.com/druni-bratani/proxodnaya/issues/111) | Ссылки на план, стенд, результаты проверок и итог защиты. | 0 |

### 2.1 Git-репозиторий и правила работы

Владелец пакета — Попов Кирилл. Плановое окно 2026-11-09 — 2026-11-15, 9 чел.-ч.

| Код | Операция | Исполнитель | Часы | Старт | Финиш | Входы | Результат | Резерв, ч |
|---|---|---|---:|---|---|---|---|---:|
| [2.1.1](https://github.com/druni-bratani/proxodnaya/issues/39) | Подготовить репозиторий и доступы | Попов Кирилл | 3 | 09.11 10:00 | 09.11 13:00 | — | Репозиторий, матрица прав и организация каталогов. | 32 |
| [2.1.2](https://github.com/druni-bratani/proxodnaya/issues/40) | Записать политику веток и ревью | Попов Кирилл | 2 | 09.11 13:00 | 09.11 15:00 | [2.1.1](https://github.com/druni-bratani/proxodnaya/issues/39) | Порядок работы с основными ветками, PR и approve. | 35 |
| [2.1.3](https://github.com/druni-bratani/proxodnaya/issues/41) | Проверить правила защиты веток | Попов Кирилл | 2 | 09.11 15:00 | 10.11 11:00 | [2.1.2](https://github.com/druni-bratani/proxodnaya/issues/40) | Описание правил ревью и обязательных проверок; проверки CI подключаются на 2.3. | 35 |
| [2.1.4](https://github.com/druni-bratani/proxodnaya/issues/42) | Подготовить шаблоны карточки и PR | Бедоев Алан | 2 | 10.11 12:00 | 10.11 14:00 | [2.1.1](https://github.com/druni-bratani/proxodnaya/issues/39) | Шаблоны с результатом, предшественником и способом приёмки. | 32 |

### 2.2 Локальное окружение

Владелец пакета — Попов Кирилл. Плановое окно 2026-11-09 — 2026-11-22, 20 чел.-ч.

| Код | Операция | Исполнитель | Часы | Старт | Финиш | Входы | Результат | Резерв, ч |
|---|---|---|---:|---|---|---|---|---:|
| [2.2.1](https://github.com/druni-bratani/proxodnaya/issues/43) | Описать запуск Java API и Compose | Попов Кирилл | 5 | 10.11 11:00 | 10.11 16:00 | [2.1.1](https://github.com/druni-bratani/proxodnaya/issues/39) | Compose запускает сервер и проверяемый health endpoint. | 41 |
| [2.2.2](https://github.com/druni-bratani/proxodnaya/issues/44) | Собрать образ Python CV | Лавров Мирослав | 4 | 09.11 13:00 | 10.11 11:00 | [2.1.1](https://github.com/druni-bratani/proxodnaya/issues/39) | Контейнер CV загружается в локальном окружении и отдаёт health. | 32 |
| [2.2.3](https://github.com/druni-bratani/proxodnaya/issues/45) | Подключить локальный dev-сервер фронтенда | Грановский Марк | 4 | 09.11 13:00 | 10.11 11:00 | [2.1.1](https://github.com/druni-bratani/proxodnaya/issues/39) | Запуск панели, киоска и экрана рабочего с заглушками. | 49 |
| [2.2.4](https://github.com/druni-bratani/proxodnaya/issues/46) | Подготовить PostgreSQL и миграции | Антоненко Илья | 5 | 09.11 13:00 | 10.11 12:00 | [2.1.1](https://github.com/druni-bratani/proxodnaya/issues/39) | Пустая тестовая БД поднимается, миграции применяются повторяемо. | 40 |
| [2.2.5](https://github.com/druni-bratani/proxodnaya/issues/47) | Свести .env.example и порядок запуска | Попов Кирилл | 2 | 11.11 14:00 | 11.11 16:00 | [2.2.1](https://github.com/druni-bratani/proxodnaya/issues/43), [2.2.2](https://github.com/druni-bratani/proxodnaya/issues/44), [2.2.3](https://github.com/druni-bratani/proxodnaya/issues/45), [2.2.4](https://github.com/druni-bratani/proxodnaya/issues/46) | Список параметров без секретов и проверенная команда запуска. | 40 |

### 2.3 Непрерывная интеграция

Владелец пакета — Попов Кирилл. Плановое окно 2026-11-16 — 2026-11-22, 14 чел.-ч.

| Код | Операция | Исполнитель | Часы | Старт | Финиш | Входы | Результат | Резерв, ч |
|---|---|---|---:|---|---|---|---|---:|
| [2.3.1](https://github.com/druni-bratani/proxodnaya/issues/48) | Подключить сборку Java и unit-тесты в CI | Попов Кирилл | 4 | 17.11 12:00 | 17.11 16:00 | [2.2.1](https://github.com/druni-bratani/proxodnaya/issues/43), [2.1.3](https://github.com/druni-bratani/proxodnaya/issues/41) | Проверка сборки и тестов Java появляется в PR. | 16 |
| [2.3.2](https://github.com/druni-bratani/proxodnaya/issues/49) | Подключить сборку и проверки интерфейсов в CI | Грановский Марк | 3 | 18.11 10:00 | 18.11 13:00 | [2.2.3](https://github.com/druni-bratani/proxodnaya/issues/45) | Проверка установки зависимостей, сборки и тестов JS в PR. | 27 |
| [2.3.3](https://github.com/druni-bratani/proxodnaya/issues/50) | Подключить проверки Python CV в CI | Лавров Мирослав | 3 | 21.11 12:00 | 21.11 15:00 | [2.2.2](https://github.com/druni-bratani/proxodnaya/issues/44) | Проверка зависимостей и тестов сервиса в PR. | 3 |
| [2.3.4](https://github.com/druni-bratani/proxodnaya/issues/51) | Подключить интеграционный тест Java–БД–CV | Антоненко Илья | 4 | 22.11 11:00 | 22.11 15:00 | [2.2.4](https://github.com/druni-bratani/proxodnaya/issues/46), [2.3.1](https://github.com/druni-bratani/proxodnaya/issues/48), [2.3.3](https://github.com/druni-bratani/proxodnaya/issues/50) | Отчёт CI по проверке миграции и вызова CV на тестовом контуре. | 1 |

### 2.4 Тестовый сервер, CD и HTTPS

Владелец пакета — Попов Кирилл. Плановое окно 2026-11-16 — 2026-11-29, 18 чел.-ч.

| Код | Операция | Исполнитель | Часы | Старт | Финиш | Входы | Результат | Резерв, ч |
|---|---|---|---:|---|---|---|---|---:|
| [2.4.1](https://github.com/druni-bratani/proxodnaya/issues/52) | Подготовить стенд для контейнеров | Попов Кирилл | 4 | 18.11 10:00 | 18.11 14:00 | [2.2.1](https://github.com/druni-bratani/proxodnaya/issues/43) | Тестовый хост запускает базовый Compose. | 16 |
| [2.4.2](https://github.com/druni-bratani/proxodnaya/issues/53) | Настроить HTTPS на стенде | Попов Кирилл | 3 | 18.11 14:00 | 19.11 11:00 | [2.4.1](https://github.com/druni-bratani/proxodnaya/issues/52) | Проверенные HTTPS, загрузка PWA и разрешение браузера для камеры киоска. | 16 |
| [2.4.3](https://github.com/druni-bratani/proxodnaya/issues/54) | Настроить выкладку тестового контура | Попов Кирилл | 5 | 19.11 11:00 | 19.11 16:00 | [2.4.2](https://github.com/druni-bratani/proxodnaya/issues/53), [2.3.1](https://github.com/druni-bratani/proxodnaya/issues/48) | Запуск выкладки и проверенный health после обновления контейнеров. | 16 |
| [2.4.4](https://github.com/druni-bratani/proxodnaya/issues/55) | Выполнить smoke стенда | Бедоев Алан | 3 | 20.11 10:00 | 20.11 13:00 | [2.4.3](https://github.com/druni-bratani/proxodnaya/issues/54) | Протокол проверки health, открытия интерфейсов и базового вызова тестового API. | 42 |
| [2.4.5](https://github.com/druni-bratani/proxodnaya/issues/56) | Проверить журналы и откат стенда | Попов Кирилл | 3 | 20.11 13:00 | 20.11 16:00 | [2.4.4](https://github.com/druni-bratani/proxodnaya/issues/55) | Инструкция и протокол отката тестовой версии. | 42 |

### 3.1 Формирование требований

Владелец пакета — Квитко Дмитрий. Плановое окно 2026-11-09 — 2026-11-22, 29 чел.-ч.

| Код | Операция | Исполнитель | Часы | Старт | Финиш | Входы | Результат | Резерв, ч |
|---|---|---|---:|---|---|---|---|---:|
| [3.1.1](https://github.com/druni-bratani/proxodnaya/issues/57) | Собрать роли и матрицу полномочий | Квитко Дмитрий | 4 | 09.11 14:00 | 10.11 12:00 | — | Таблица «рабочий / охрана / администратор» и допустимые действия. | 31 |
| [3.1.2](https://github.com/druni-bratani/proxodnaya/issues/58) | Расписать сценарии прохода и администрирования | Квитко Дмитрий | 8 | 10.11 14:00 | 11.11 16:00 | [3.1.1](https://github.com/druni-bratani/proxodnaya/issues/57) | Шаги, входы, выходы и ошибки для регистрации, входа и выхода. | 40 |
| [3.1.3](https://github.com/druni-bratani/proxodnaya/issues/59) | Разобрать правила допуска и смен | Антоненко Илья | 5 | 10.11 12:00 | 11.11 11:00 | [3.1.1](https://github.com/druni-bratani/proxodnaya/issues/57) | Таблица допусков, смен и причин отказа для сценариев аналитика. | 40 |
| [3.1.4](https://github.com/druni-bratani/proxodnaya/issues/60) | Выдать приёмочные сценарии и DoD | Квитко Дмитрий | 5 | 12.11 10:00 | 12.11 15:00 | [3.1.2](https://github.com/druni-bratani/proxodnaya/issues/58), [3.1.3](https://github.com/druni-bratani/proxodnaya/issues/59) | Матрица требований и проверок с ожидаемыми результатами. | 51 |
| [3.1.5](https://github.com/druni-bratani/proxodnaya/issues/61) | Определить метрики и условия проверки CV | Лавров Мирослав | 4 | 10.11 12:00 | 10.11 16:00 | [3.1.1](https://github.com/druni-bratani/proxodnaya/issues/57) | Методика расчёта FAR/FRR, сбора контрольных примеров и измерения задержки. | 31 |
| [3.1.6](https://github.com/druni-bratani/proxodnaya/issues/62) | Записать требования безопасности и хранения | Попов Кирилл | 3 | 11.11 11:00 | 11.11 14:00 | [3.1.3](https://github.com/druni-bratani/proxodnaya/issues/59), [3.1.5](https://github.com/druni-bratani/proxodnaya/issues/61) | Принципы доступа, хранения, удаления данных и аудита. | 40 |

### 3.2 Архитектура и интерфейсы

Владелец пакета — Попов Кирилл. Плановое окно 2026-11-16 — 2026-11-22, 30 чел.-ч.

| Код | Операция | Исполнитель | Часы | Старт | Финиш | Входы | Результат | Резерв, ч |
|---|---|---|---:|---|---|---|---|---:|
| [3.2.1](https://github.com/druni-bratani/proxodnaya/issues/63) | Спроектировать сущности и OpenAPI ядра | Попов Кирилл | 8 | 16.11 10:00 | 17.11 12:00 | [3.1.2](https://github.com/druni-bratani/proxodnaya/issues/58), [3.1.3](https://github.com/druni-bratani/proxodnaya/issues/59) | ER-схема и черновик OpenAPI для API допуска, смен и событий. | 16 |
| [3.2.2](https://github.com/druni-bratani/proxodnaya/issues/64) | Зафиксировать контракт Java–CV | Лавров Мирослав | 4 | 16.11 10:00 | 16.11 14:00 | [3.1.5](https://github.com/druni-bratani/proxodnaya/issues/61) | Структуры запроса и ответа, таймаут и словарь отказов. | 1 |
| [3.2.3](https://github.com/druni-bratani/proxodnaya/issues/65) | Спроектировать прототипы интерфейсов | Грановский Марк | 12 | 16.11 10:00 | 17.11 16:00 | [3.1.2](https://github.com/druni-bratani/proxodnaya/issues/58) | Прототипы киоска, телефона и админ-панели с состояниями ошибок. | 24 |
| [3.2.4](https://github.com/druni-bratani/proxodnaya/issues/66) | Провести ревью прототипов по сценариям | Квитко Дмитрий | 4 | 18.11 10:00 | 18.11 14:00 | [3.2.3](https://github.com/druni-bratani/proxodnaya/issues/65), [3.1.4](https://github.com/druni-bratani/proxodnaya/issues/60) | Таблица расхождений по потоку и сообщениям с решением по каждому. | 24 |
| [3.2.5](https://github.com/druni-bratani/proxodnaya/issues/67) | Зафиксировать контракты для разработки | Попов Кирилл | 2 | 20.11 10:00 | 20.11 12:00 | [3.2.1](https://github.com/druni-bratani/proxodnaya/issues/63), [3.2.2](https://github.com/druni-bratani/proxodnaya/issues/64), [3.2.4](https://github.com/druni-bratani/proxodnaya/issues/66), [3.1.6](https://github.com/druni-bratani/proxodnaya/issues/62) | Согласованные OpenAPI, контракт CV и прототипы как вход разработчикам. | 16 |

### 4.1 Рабочие и допуски

Владелец пакета — Антоненко Илья. Плановое окно 2026-11-23 — 2026-11-29, 35 чел.-ч.

| Код | Операция | Исполнитель | Часы | Старт | Финиш | Входы | Результат | Резерв, ч |
|---|---|---|---:|---|---|---|---|---:|
| [4.1.1](https://github.com/druni-bratani/proxodnaya/issues/68) | Уточнить поля и правила карточки рабочего | Квитко Дмитрий | 3 | 23.11 10:00 | 23.11 13:00 | [3.1.4](https://github.com/druni-bratani/proxodnaya/issues/60), [3.2.5](https://github.com/druni-bratani/proxodnaya/issues/67) | Справочник статусов, обязательных полей и сроков допуска. | 25 |
| [4.1.2](https://github.com/druni-bratani/proxodnaya/issues/69) | Разработать БД и CRUD рабочих | Антоненко Илья | 10 | 23.11 13:00 | 25.11 11:00 | [4.1.1](https://github.com/druni-bratani/proxodnaya/issues/68) | Миграции, API списка, создания, редактирования и блокировки. | 25 |
| [4.1.3](https://github.com/druni-bratani/proxodnaya/issues/70) | Разработать проверку допуска и прав роли | Попов Кирилл | 8 | 23.11 13:00 | 24.11 15:00 | [4.1.1](https://github.com/druni-bratani/proxodnaya/issues/68) | Сервер применяет правила площадки и роли и возвращает код отказа. | 27 |
| [4.1.4](https://github.com/druni-bratani/proxodnaya/issues/71) | Собрать формы рабочих и управления допусками | Грановский Марк | 10 | 23.11 13:00 | 25.11 11:00 | [4.1.1](https://github.com/druni-bratani/proxodnaya/issues/68) | Готовые формы по OpenAPI на заглушках с валидацией и состояниями экрана. | 25 |
| [4.1.5](https://github.com/druni-bratani/proxodnaya/issues/72) | Проверить интеграцию форм и допуска | Бедоев Алан | 4 | 25.11 11:00 | 25.11 15:00 | [4.1.2](https://github.com/druni-bratani/proxodnaya/issues/69), [4.1.3](https://github.com/druni-bratani/proxodnaya/issues/70), [4.1.4](https://github.com/druni-bratani/proxodnaya/issues/71) | Протокол создания, блокировки и отказа при отсутствии допуска на стенде. | 25 |

### 4.2 Приложение рабочего и QR-пропуск

Владелец пакета — Лавров Мирослав. Плановое окно 2026-11-23 — 2026-12-06, 30 чел.-ч.

| Код | Операция | Исполнитель | Часы | Старт | Финиш | Входы | Результат | Резерв, ч |
|---|---|---|---:|---|---|---|---|---:|
| [4.2.1](https://github.com/druni-bratani/proxodnaya/issues/73) | Разработать выдачу и проверку QR-пропуска | Попов Кирилл | 9 | 24.11 15:00 | 26.11 12:00 | [3.2.5](https://github.com/druni-bratani/proxodnaya/issues/67) | API выдачи и проверки срока, подписи и однократного использования. | 31 |
| [4.2.2](https://github.com/druni-bratani/proxodnaya/issues/74) | Собрать PWA и офлайн-показ выданного пропуска | Лавров Мирослав | 10 | 25.11 13:00 | 27.11 11:00 | [3.2.5](https://github.com/druni-bratani/proxodnaya/issues/67) | PWA показывает заранее выданный действующий QR без сети телефона. | 29 |
| [4.2.3](https://github.com/druni-bratani/proxodnaya/issues/75) | Разработать блок статуса допуска и смены | Грановский Марк | 5 | 25.11 11:00 | 25.11 16:00 | [3.2.5](https://github.com/druni-bratani/proxodnaya/issues/67) | Состояния допуска и смены по согласованному контракту. | 36 |
| [4.2.4](https://github.com/druni-bratani/proxodnaya/issues/76) | Проверить срок и повторное предъявление QR | Антоненко Илья | 3 | 26.11 14:00 | 27.11 11:00 | [4.2.1](https://github.com/druni-bratani/proxodnaya/issues/73) | Набор позитивных и отрицательных тестов API пропуска. | 29 |
| [4.2.5](https://github.com/druni-bratani/proxodnaya/issues/77) | Проверить PWA на мобильном и без сети | Квитко Дмитрий | 3 | 27.11 11:00 | 27.11 14:00 | [4.2.2](https://github.com/druni-bratani/proxodnaya/issues/74), [4.2.3](https://github.com/druni-bratani/proxodnaya/issues/75), [4.2.4](https://github.com/druni-bratani/proxodnaya/issues/76) | Протокол установки, показа QR и прохождения с подключённым киоском. | 29 |

### 4.3-ML Обучение и оценка CV-модели

Владелец пакета — Лавров Мирослав. Плановое окно 2026-11-16 — 2026-11-29, 33 чел.-ч.

| Код | Операция | Исполнитель | Часы | Старт | Финиш | Входы | Результат | Резерв, ч |
|---|---|---|---:|---|---|---|---|---:|
| [4.3-ML.1](https://github.com/druni-bratani/proxodnaya/issues/78) | Подготовить датасет и базовый прогон модели | Лавров Мирослав | 10 | 16.11 14:00 | 18.11 12:00 | [3.1.5](https://github.com/druni-bratani/proxodnaya/issues/61) | Обезличенный манифест splits, параметры baseline и его метрики. | 1 |
| [4.3-ML.2](https://github.com/druni-bratani/proxodnaya/issues/79) | Настроить модель и откалибровать пороги | Лавров Мирослав | 18 | 18.11 12:00 | 21.11 12:00 | [4.3-ML.1](https://github.com/druni-bratani/proxodnaya/issues/78) | Три расчётных дня калибровки, график ошибок и рекомендуемый порог. | 1 |
| [4.3-ML.3](https://github.com/druni-bratani/proxodnaya/issues/92) | Проверить метрики и оформить выпуск модели | Антоненко Илья | 5 | 21.11 12:00 | 22.11 11:00 | [4.3-ML.2](https://github.com/druni-bratani/proxodnaya/issues/79) | Протокол независимой проверки, идентификатор версии и ограничения. | 1 |

### 4.3 Сервис проверки лица

Владелец пакета — Лавров Мирослав. Плановое окно 2026-11-23 — 2026-12-06, 33 чел.-ч.

| Код | Операция | Исполнитель | Часы | Старт | Финиш | Входы | Результат | Резерв, ч |
|---|---|---|---:|---|---|---|---|---:|
| [4.3.1](https://github.com/druni-bratani/proxodnaya/issues/93) | Разработать регистрацию эталонного образца | Лавров Мирослав | 6 | 23.11 10:00 | 23.11 16:00 | [3.2.2](https://github.com/druni-bratani/proxodnaya/issues/64) | CV принимает тестовый эталон и возвращает идентификатор либо отказ. | 29 |
| [4.3.2](https://github.com/druni-bratani/proxodnaya/issues/94) | Подключить проверку совпадения и живости | Лавров Мирослав | 9 | 24.11 10:00 | 25.11 13:00 | [4.3.1](https://github.com/druni-bratani/proxodnaya/issues/93), [4.3-ML.3](https://github.com/druni-bratani/proxodnaya/issues/92) | Версия сервиса с согласованными порогами и диагностическими кодами. | 29 |
| [4.3.3](https://github.com/druni-bratani/proxodnaya/issues/95) | Разработать Java-клиент CV на заглушке | Попов Кирилл | 8 | 26.11 12:00 | 27.11 14:00 | [3.2.2](https://github.com/druni-bratani/proxodnaya/issues/64), [3.2.5](https://github.com/druni-bratani/proxodnaya/issues/67) | Интерфейс, таймаут и обработка ошибок на тестовом адаптере. | 37 |
| [4.3.4](https://github.com/druni-bratani/proxodnaya/issues/96) | Проверить качество распознавания на выборке | Антоненко Илья | 4 | 25.11 13:00 | 26.11 11:00 | [4.3.2](https://github.com/druni-bratani/proxodnaya/issues/94) | Сводка результатов по освещению, положению лица и качеству снимка. | 29 |
| [4.3.5](https://github.com/druni-bratani/proxodnaya/issues/97) | Проверить интеграцию CV и сценарии отказа | Бедоев Алан | 3 | 27.11 14:00 | 28.11 11:00 | [4.3.2](https://github.com/druni-bratani/proxodnaya/issues/94), [4.3.3](https://github.com/druni-bratani/proxodnaya/issues/95) | Протокол несовпадения и недоступности CV с ручной проверкой охраны. | 46 |
| [4.3.6](https://github.com/druni-bratani/proxodnaya/issues/98) | Проверить реакцию на недопустимые материалы | Антоненко Илья | 3 | 26.11 11:00 | 26.11 14:00 | [4.3.4](https://github.com/druni-bratani/proxodnaya/issues/96) | Протокол корректного отказа на разрешённых тестовых примерах. | 29 |

### 4.4 Киоск проходной

Владелец пакета — Лавров Мирослав. Плановое окно 2026-11-30 — 2026-12-06, 34 чел.-ч.

| Код | Операция | Исполнитель | Часы | Старт | Финиш | Входы | Результат | Резерв, ч |
|---|---|---|---:|---|---|---|---|---:|
| [4.4.1](https://github.com/druni-bratani/proxodnaya/issues/99) | Подключить камеру и чтение QR в киоске | Лавров Мирослав | 6 | 30.11 10:00 | 30.11 16:00 | [3.2.3](https://github.com/druni-bratani/proxodnaya/issues/65), [2.4.2](https://github.com/druni-bratani/proxodnaya/issues/53) | Киоск читает QR, запрашивает камеру и отображает состояния оборудования. | 22 |
| [4.4.2](https://github.com/druni-bratani/proxodnaya/issues/80) | Собрать серверный сценарий принятия решения | Попов Кирилл | 12 | 30.11 10:00 | 01.12 16:00 | [4.2.1](https://github.com/druni-bratani/proxodnaya/issues/73), [4.3.3](https://github.com/druni-bratani/proxodnaya/issues/95), [4.1.3](https://github.com/druni-bratani/proxodnaya/issues/70) | Два расчётных дня на оркестрацию QR, допуска, смены и ответа CV. | 23 |
| [4.4.3](https://github.com/druni-bratani/proxodnaya/issues/81) | Подключить экран результата прохода | Грановский Марк | 5 | 01.12 10:00 | 01.12 15:00 | [4.4.1](https://github.com/druni-bratani/proxodnaya/issues/99) | Успешный проход, причина отказа и ручная проверка отображаются по контракту. | 22 |
| [4.4.4](https://github.com/druni-bratani/proxodnaya/issues/82) | Разработать журнал событий входа и выхода | Антоненко Илья | 7 | 01.12 14:00 | 02.12 15:00 | [4.1.2](https://github.com/druni-bratani/proxodnaya/issues/69), [3.2.1](https://github.com/druni-bratani/proxodnaya/issues/63) | Сохраняются попытка, решение, время и журнал ручных проверок. | 15 |
| [4.4.5](https://github.com/druni-bratani/proxodnaya/issues/83) | Проверить сквозной проход через киоск | Бедоев Алан | 4 | 02.12 15:00 | 03.12 13:00 | [4.4.2](https://github.com/druni-bratani/proxodnaya/issues/80), [4.4.3](https://github.com/druni-bratani/proxodnaya/issues/81), [4.4.4](https://github.com/druni-bratani/proxodnaya/issues/82), [4.3.5](https://github.com/druni-bratani/proxodnaya/issues/97) | Протокол успешных и отказных сценариев, сбоев камеры и сети. | 18 |

### 4.5 Смены и учёт рабочего времени

Владелец пакета — Антоненко Илья. Плановое окно 2026-11-30 — 2026-12-06, 26 чел.-ч.

| Код | Операция | Исполнитель | Часы | Старт | Финиш | Входы | Результат | Резерв, ч |
|---|---|---|---:|---|---|---|---|---:|
| [4.5.1](https://github.com/druni-bratani/proxodnaya/issues/84) | Уточнить табельные правила и ночные смены | Квитко Дмитрий | 4 | 30.11 10:00 | 30.11 14:00 | [3.1.3](https://github.com/druni-bratani/proxodnaya/issues/59) | Примеры расчёта с пропуском выхода, переходом суток и несколькими проходами. | 15 |
| [4.5.2](https://github.com/druni-bratani/proxodnaya/issues/85) | Разработать назначения и расписание смен | Антоненко Илья | 6 | 30.11 14:00 | 01.12 14:00 | [4.5.1](https://github.com/druni-bratani/proxodnaya/issues/84), [4.1.2](https://github.com/druni-bratani/proxodnaya/issues/69) | API смен и назначения рабочего, проверенная запись в БД. | 15 |
| [4.5.3](https://github.com/druni-bratani/proxodnaya/issues/86) | Разработать расчёт отработанного времени | Антоненко Илья | 7 | 02.12 15:00 | 03.12 16:00 | [4.5.2](https://github.com/druni-bratani/proxodnaya/issues/85), [4.4.4](https://github.com/druni-bratani/proxodnaya/issues/82) | Сервис склеивает события и маркирует неполные смены. | 15 |
| [4.5.4](https://github.com/druni-bratani/proxodnaya/issues/87) | Собрать экран смен и рабочего времени | Грановский Марк | 6 | 01.12 15:00 | 02.12 15:00 | [4.5.1](https://github.com/druni-bratani/proxodnaya/issues/84), [3.2.5](https://github.com/druni-bratani/proxodnaya/issues/67) | Экран по контракту с преемственным отображением пустых и неполных данных. | 22 |
| [4.5.5](https://github.com/druni-bratani/proxodnaya/issues/88) | Сверить табель с контрольными сценариями | Бедоев Алан | 3 | 04.12 10:00 | 04.12 13:00 | [4.5.3](https://github.com/druni-bratani/proxodnaya/issues/86), [4.5.4](https://github.com/druni-bratani/proxodnaya/issues/87) | Протокол проверки ночной, неполной и составной смен. | 15 |

### 4.6 Панель администратора и отчётность

Владелец пакета — Грановский Марк. Плановое окно 2026-11-30 — 2026-12-13, 29 чел.-ч.

| Код | Операция | Исполнитель | Часы | Старт | Финиш | Входы | Результат | Резерв, ч |
|---|---|---|---:|---|---|---|---|---:|
| [4.6.1](https://github.com/druni-bratani/proxodnaya/issues/89) | Разработать API журнала и присутствия | Антоненко Илья | 8 | 04.12 10:00 | 05.12 12:00 | [4.4.4](https://github.com/druni-bratani/proxodnaya/issues/82) | Ответы со списком присутствующих, фильтрами и постраничной выдачей. | 27 |
| [4.6.2](https://github.com/druni-bratani/proxodnaya/issues/90) | Собрать экран присутствия и журнал событий | Грановский Марк | 10 | 02.12 15:00 | 04.12 13:00 | [3.2.5](https://github.com/druni-bratani/proxodnaya/issues/67), [4.1.4](https://github.com/druni-bratani/proxodnaya/issues/71) | Витрина на заглушках с фильтрами по рабочему, дате и результату. | 32 |
| [4.6.3](https://github.com/druni-bratani/proxodnaya/issues/91) | Подключить панель к API и учёту времени | Грановский Марк | 7 | 05.12 12:00 | 06.12 13:00 | [4.6.1](https://github.com/druni-bratani/proxodnaya/issues/89), [4.6.2](https://github.com/druni-bratani/proxodnaya/issues/90), [4.5.3](https://github.com/druni-bratani/proxodnaya/issues/86) | Данные панели получаются из API, поддерживаются загрузка, отказ и пустая выдача. | 27 |
| [4.6.4](https://github.com/druni-bratani/proxodnaya/issues/100) | Проверить корректность панели и фильтров | Квитко Дмитрий | 4 | 06.12 13:00 | 07.12 11:00 | [4.6.3](https://github.com/druni-bratani/proxodnaya/issues/91) | Протокол сопоставления экрана с событиями и табелем. | 27 |

### 5.1 Сквозное тестирование и регресс

Владелец пакета — Бедоев Алан. Плановое окно 2026-12-07 — 2026-12-13, 31 чел.-ч.

| Код | Операция | Исполнитель | Часы | Старт | Финиш | Входы | Результат | Резерв, ч |
|---|---|---|---:|---|---|---|---|---:|
| [5.1.1](https://github.com/druni-bratani/proxodnaya/issues/101) | Составить интеграционный тест-план | Бедоев Алан | 4 | 07.12 10:00 | 07.12 14:00 | [3.1.4](https://github.com/druni-bratani/proxodnaya/issues/60) | Матрица предусловие–данные–шаги–результат для сценариев MVP. | 19 |
| [5.1.2](https://github.com/druni-bratani/proxodnaya/issues/102) | Прогнать проверки API–БД–CV на стенде | Антоненко Илья | 5 | 07.12 14:00 | 08.12 13:00 | [5.1.1](https://github.com/druni-bratani/proxodnaya/issues/101), [4.4.5](https://github.com/druni-bratani/proxodnaya/issues/83), [4.5.5](https://github.com/druni-bratani/proxodnaya/issues/88), [2.4.5](https://github.com/druni-bratani/proxodnaya/issues/56) | Отчёт сквозных проверок и ссылки на найденные дефекты. | 19 |
| [5.1.3](https://github.com/druni-bratani/proxodnaya/issues/103) | Проверить интерфейсы на целевых устройствах | Квитко Дмитрий | 4 | 07.12 14:00 | 08.12 12:00 | [5.1.1](https://github.com/druni-bratani/proxodnaya/issues/101), [4.2.5](https://github.com/druni-bratani/proxodnaya/issues/77), [4.4.5](https://github.com/druni-bratani/proxodnaya/issues/83) | Матрица компьютер, телефон и киоск с результатами сценариев. | 24 |
| [5.1.4](https://github.com/druni-bratani/proxodnaya/issues/104) | Измерить задержку прохода и отказоустойчивость | Лавров Мирослав | 4 | 07.12 14:00 | 08.12 12:00 | [5.1.1](https://github.com/druni-bratani/proxodnaya/issues/101), [4.4.5](https://github.com/druni-bratani/proxodnaya/issues/83) | Сводка времени ответа и поведения при недоступности CV. | 24 |
| [5.1.5](https://github.com/druni-bratani/proxodnaya/issues/105) | Выделить слот на исправления и собрать релиз-кандидат | Попов Кирилл | 6 | 09.12 11:00 | 10.12 11:00 | [5.1.2](https://github.com/druni-bratani/proxodnaya/issues/102), [5.1.3](https://github.com/druni-bratani/proxodnaya/issues/103), [5.1.4](https://github.com/druni-bratani/proxodnaya/issues/104), [5.1.7](https://github.com/druni-bratani/proxodnaya/issues/107) | Список исправлений, версия стенда и оставшиеся ограничения. | 19 |
| [5.1.6](https://github.com/druni-bratani/proxodnaya/issues/106) | Выполнить регресс и подготовить приёмку M3 | Бедоев Алан | 4 | 10.12 11:00 | 10.12 15:00 | [5.1.5](https://github.com/druni-bratani/proxodnaya/issues/105), [4.6.4](https://github.com/druni-bratani/proxodnaya/issues/100) | Отчёт повторной проверки, решение по готовности MVP. | 19 |
| [5.1.7](https://github.com/druni-bratani/proxodnaya/issues/107) | Проверить обязательные сценарии безопасности | Антоненко Илья | 4 | 08.12 13:00 | 09.12 11:00 | [5.1.1](https://github.com/druni-bratani/proxodnaya/issues/101), [4.4.5](https://github.com/druni-bratani/proxodnaya/issues/83), [4.2.4](https://github.com/druni-bratani/proxodnaya/issues/76) | Протокол проверки повтора QR, изоляции данных и границ ролей на стенде. | 19 |

### 5.2 Документация и демонстрация

Владелец пакета — Квитко Дмитрий. Плановое окно 2026-12-14 — 2026-12-20, 18 чел.-ч.

| Код | Операция | Исполнитель | Часы | Старт | Финиш | Входы | Результат | Резерв, ч |
|---|---|---|---:|---|---|---|---|---:|
| [5.2.1](https://github.com/druni-bratani/proxodnaya/issues/108) | Оформить пользовательские инструкции | Квитко Дмитрий | 6 | 14.12 10:00 | 14.12 16:00 | [4.6.4](https://github.com/druni-bratani/proxodnaya/issues/100), [5.1.6](https://github.com/druni-bratani/proxodnaya/issues/106) | Три короткие инструкции для рабочего, охраны и администратора. | 26 |
| [5.2.2](https://github.com/druni-bratani/proxodnaya/issues/109) | Оформить инструкцию по развёртыванию и восстановлению | Попов Кирилл | 5 | 14.12 10:00 | 14.12 15:00 | [2.4.5](https://github.com/druni-bratani/proxodnaya/issues/56), [5.1.6](https://github.com/druni-bratani/proxodnaya/issues/106) | Последовательность запуска, health-check и регламент восстановления. | 27 |
| [5.2.3](https://github.com/druni-bratani/proxodnaya/issues/110) | Подготовить сценарий демонстрации | Бедоев Алан | 4 | 14.12 10:00 | 14.12 14:00 | [5.1.6](https://github.com/druni-bratani/proxodnaya/issues/106) | Порядок показа, тестовые данные и резервный показ. | 28 |
| [5.2.4](https://github.com/druni-bratani/proxodnaya/issues/111) | Провести репетицию демонстрации | Бедоев Алан | 3 | 15.12 10:00 | 15.12 13:00 | [5.2.1](https://github.com/druni-bratani/proxodnaya/issues/108), [5.2.2](https://github.com/druni-bratani/proxodnaya/issues/109), [5.2.3](https://github.com/druni-bratani/proxodnaya/issues/110) | Проверенный стенд, подтверждение владельцев и список замечаний. | 26 |
