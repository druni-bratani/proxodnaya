package ru.proxodnaya.people.features.journal.model;

import java.time.Instant;
import java.util.UUID;

/**
 * Событие журнала проходов (операция 4.4.4).
 * Фиксирует каждое решение сервера: вход, выход и отказ с причиной.
 *
 * @param workerId рабочий, если определён
 * @param siteId площадка
 * @param kind тип события
 * @param reason причина решения
 * @param happenedAt момент события
 */
public record PassageEvent(UUID workerId, UUID siteId, Kind kind, String reason, Instant happenedAt) {

    /**
     * Тип события прохода.
     */
    public enum Kind {
        ENTRY,
        EXIT,
        DENIED
    }
}
