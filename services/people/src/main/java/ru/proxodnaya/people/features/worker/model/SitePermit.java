package ru.proxodnaya.people.features.worker.model;

import java.time.Instant;

/**
 * Текущий срок допуска к площадке.
 *
 * @param startsAt начало действия
 * @param endsAt окончание действия
 * @param revoked признак отзыва
 */
public record SitePermit(Instant startsAt, Instant endsAt, boolean revoked) {

    /**
     * Проверяет срок и отзыв.
     *
     * @param now серверное время
     * @return результат проверки
     */
    public Decision decisionAt(Instant now) {
        if (revoked) {
            return Decision.ACCESS_REVOKED;
        }
        return now.isBefore(startsAt) ? Decision.ACCESS_NOT_STARTED
                : now.isBefore(endsAt) ? Decision.ALLOWED : Decision.ACCESS_EXPIRED;
    }

    /**
     * Причина решения о допуске к площадке.
     */
    public enum Decision {
        ALLOWED,
        WORKER_NOT_FOUND,
        WORKER_BLOCKED,
        ACCESS_MISSING,
        ACCESS_REVOKED,
        ACCESS_NOT_STARTED,
        ACCESS_EXPIRED
    }
}
