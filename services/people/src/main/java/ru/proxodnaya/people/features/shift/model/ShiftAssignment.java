package ru.proxodnaya.people.features.shift.model;

import java.time.Instant;

/**
 * Назначение смены рабочему (операция 4.5.2).
 * Ночные смены пересекают полночь: конец раньше начала по времени суток,
 * поэтому храним моменты, а не время суток.
 *
 * @param shiftId смена из расписания
 * @param startsAt начало
 * @param endsAt окончание
 */
public record ShiftAssignment(UUID shiftId, Instant startsAt, Instant endsAt) {

    /**
     * Проверяет, что окончание позже начала.
     *
     * @return true при корректном интервале
     */
    public boolean wellFormed() {
        return endsAt.isAfter(startsAt);
    }

    /**
     * Проверяет пересечение двух назначений одного рабочего.
     *
     * @param other другое назначение
     * @return true, если интервалы пересекаются
     */
    public boolean overlaps(ShiftAssignment other) {
        return startsAt.isBefore(other.endsAt) && other.startsAt.isBefore(endsAt);
    }

    /**
     * Тип идентификатора смены.
     */
    public record UUID(java.util.UUID value) {
    }
}
