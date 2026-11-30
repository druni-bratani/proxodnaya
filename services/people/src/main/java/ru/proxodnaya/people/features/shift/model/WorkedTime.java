package ru.proxodnaya.people.features.shift.model;

import java.time.Duration;
import java.time.Instant;
import java.util.List;

/**
 * Расчёт отработанного времени (операция 4.5.3).
 * Отработанное время — сумма пересечений интервалов «вход–выход»
 * с интервалом назначенной смены. Правила — docs/shift-rules.md.
 */
public final class WorkedTime {

    private WorkedTime() {
    }

    /**
     * Считает отработанное время внутри смены.
     *
     * @param shift назначенная смена
     * @param intervals интервалы входа-выхода
     * @return отработанное время и признак неполных записей
     */
    public static Result within(ShiftAssignment shift, List<Interval> intervals) {
        Duration total = Duration.ZERO;
        boolean incomplete = false;
        for (Interval interval : intervals) {
            if (!interval.complete()) {
                incomplete = true;
                continue;
            }
            Instant start = interval.entry().isAfter(shift.startsAt()) ? interval.entry() : shift.startsAt();
            Instant end = interval.exit().isBefore(shift.endsAt()) ? interval.exit() : shift.endsAt();
            if (end.isAfter(start)) {
                total = total.plus(Duration.between(start, end));
            }
        }
        return new Result(total, incomplete);
    }

    /**
     * Пара «вход–выход» из журнала. Выход может отсутствовать — запись неполная.
     *
     * @param entry вход
     * @param exit выход или null
     */
    public record Interval(Instant entry, Instant exit) {

        /**
         * Проверяет полноту пары.
         *
         * @return true, если выход зафиксирован
         */
        public boolean complete() {
            return exit != null;
        }
    }


    /**
     * Итог расчёта.
     *
     * @param duration отработанное время
     * @param incomplete есть неполные записи на ручное закрытие
     */
    public record Result(Duration duration, boolean incomplete) {
    }
}
