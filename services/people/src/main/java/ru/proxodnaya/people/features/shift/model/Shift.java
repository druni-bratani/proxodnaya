package ru.proxodnaya.people.features.shift.model;

import java.time.LocalTime;
import java.util.UUID;

/**
 * Смена в расписании площадки.
 *
 * @param id идентификатор
 * @param name название
 * @param startsInDay время начала в сутках
 * @param endsInDay время окончания в сутках
 * @param overnight пересекает ли полночь
 */
public record Shift(UUID id, String name, LocalTime startsInDay, LocalTime endsInDay, boolean overnight) {

    /**
     * Собирает смену, определяя ночную по порядку времён.
     *
     * @param id идентификатор
     * @param name название
     * @param startsInDay начало
     * @param endsInDay окончание
     * @return смена
     */
    public static Shift of(UUID id, String name, LocalTime startsInDay, LocalTime endsInDay) {
        return new Shift(id, name, startsInDay, endsInDay, !endsInDay.isAfter(startsInDay));
    }
}
