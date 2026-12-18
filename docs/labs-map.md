# Карта лабораторных работ — где что лежит

Навигация для защиты: какая лабораторная → какие артефакты и документы к ней относятся.

| ЛР | Тема | Артефакты в репозитории | Ключевые задачи/вехи |
|---|---|---|---|
| ЛР1–2 | Устав проекта, команда, границы MVP | `docs/charter.md`, `docs/team.md`, `docs/mvp-scope.md` | 1.1.x, веха «Инициация» |
| ЛР3 | Иерархическая структура работ | `docs/wbs.md`, `docs/project-backlog.csv` | пакеты 1–5 ИСР |
| ЛР4–5 | Оценка трудоёмкости PERT | `docs/pert-estimates.md` (таблица O/M/P и формула te), `docs/work-plan.csv` (колонки «План, ч», «Резерв») | операции плана |
| ЛР6–7 | Календарное планирование, диаграмма Ганта | `docs/work-plan.csv` (даты, входы), онлайн-Гант [gant.bratancorp.online](https://gant.bratancorp.online) | вехи M1–M4 |
| ЛР8 | Управление рисками | `docs/risks-registry.md` (RBS, матрица 5×5, план ТОП-5), `docs/cv-risks.md` | операции 5.3.x |
| ЛР9 | Метод освоенного объёма (EVM) | **`docs/lr9-evm-report.md`** + `docs/lr9-evm.xlsx` — таблица всех пакетов ИСР, пошаговые расчёты SPI/CPI/EAC, управленческие действия | контрольная неделя 30.11–04.12 |
| ЛР10–14 | Оперативное управление | **`docs/lr10-14-ops-report.md`** — единый отчёт: спринт и летучка (Бедоев), поток и CFD (Попов), качество и баги (Антоненко), коммуникации (Бедоев), статус-отчёт и Sprint Review (Квитко), ADR (Лавров), управление изменениями (Грановский) | баги #136–139, спринт 07–12.12 |
| ЛР15–16 | Завершение проекта и защита портфолио | **`docs/lr15-16-final-report.md`** — персональная трассируемость и аудит рисков, Burndown/Velocity, приёмка по уставу, ретроспектива, Lessons Learned, акт закрытия; `docs/presentation.pptx` + `docs/presentation-speech.md` — презентация и доклад | финальный спринт 07–18.12, защита 19.12 |

## Подтверждающие документы разработки (протоколы проверок)

QR-пропуска (`qr-verification.md`), PWA (`pwa-mobile-check.md`), CV-интеграция (`cv-integration-check.md`, `cv-model-release.md`, `cv-quality-report.md`), киоск (`kiosk-e2e-check.md`), табель (`timesheet-control-check.md`, `shift-rules.md`), панель (`admin-panel-review.md`), сквозное тестирование (`integration-test-plan.md`, `integration-check-report.md`, `device-check-report.md`, `passage-latency-report.md`, `security-scenarios-check.md`), приёмка (`release-candidate-03.md`, `m3-acceptance.md`), стенд (`stand-setup.md`).

Скриншоты интерфейсов: `docs/screenshots/` — пропуск рабочего, киоск, экран смен, панель, канбан-доска спринта, CFD, бэклог после CCB.
