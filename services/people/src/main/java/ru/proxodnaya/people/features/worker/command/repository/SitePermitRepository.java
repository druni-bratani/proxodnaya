package ru.proxodnaya.people.features.worker.command.repository;

import java.time.Instant;
import java.time.ZoneOffset;
import java.util.Optional;
import java.util.UUID;

import org.jooq.DSLContext;
import org.springframework.stereotype.Repository;

import ru.proxodnaya.people.features.worker.model.SitePermit;
import ru.proxodnaya.people.jooq.Tables;

/**
 * История выдачи и отзыва допуска с указанием оператора.
 */
@Repository
public class SitePermitRepository {

    private final DSLContext dsl;

    public SitePermitRepository(DSLContext dsl) {
        this.dsl = dsl;
    }

    /**
     * Читает последнее изменение допуска.
     *
     * @param workerId рабочий
     * @param siteId площадка
     * @return последнее состояние
     */
    public Optional<SitePermit> current(UUID workerId, UUID siteId) {
        var changes = Tables.WORKER_SITE_ACCESS_CHANGES;
        return dsl.select(changes.STARTS_AT, changes.ENDS_AT, changes.REVOKED)
                .from(changes)
                .where(changes.WORKER_ID.eq(workerId).and(changes.SITE_ID.eq(siteId)))
                .orderBy(changes.ID.desc())
                .limit(1)
                .fetchOptional(row -> new SitePermit(row.value1().toInstant(), row.value2().toInstant(), row.value3()));
    }

    /**
     * Записывает новое состояние допуска.
     *
     * @param workerId рабочий
     * @param siteId площадка
     * @param permit новое состояние
     * @param now серверное время
     * @param operator оператор
     */
    public void append(UUID workerId, UUID siteId, SitePermit permit, Instant now, String operator) {
        var changes = Tables.WORKER_SITE_ACCESS_CHANGES;
        dsl.insertInto(changes)
                .set(changes.WORKER_ID, workerId)
                .set(changes.SITE_ID, siteId)
                .set(changes.STARTS_AT, permit.startsAt().atOffset(ZoneOffset.UTC))
                .set(changes.ENDS_AT, permit.endsAt().atOffset(ZoneOffset.UTC))
                .set(changes.REVOKED, permit.revoked())
                .set(changes.CHANGED_AT, now.atOffset(ZoneOffset.UTC))
                .set(changes.CHANGED_BY, operator)
                .execute();
    }
}
