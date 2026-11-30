package ru.proxodnaya.people.features.pass.command.repository;

import java.time.Instant;
import java.time.ZoneOffset;
import java.util.UUID;

import org.jooq.DSLContext;
import org.jooq.impl.DSL;
import org.springframework.stereotype.Repository;

/**
 * Журнал предъявлений пропусков. Хранит nonce каждого принятого QR,
 * чтобы повторное предъявление того же пропуска отклонялось.
 * Таблица читается по имени без генерации jOOQ — миграция единственный источник схемы.
 */
@Repository
public class PassPresentationRepository {

    private static final org.jooq.Table<?> PASS_PRESENTATIONS = DSL.table(DSL.name("pass_presentations"));
    private static final org.jooq.Field<UUID> NONCE = DSL.field(DSL.name("nonce"), UUID.class);
    private static final org.jooq.Field<UUID> WORKER_ID = DSL.field(DSL.name("worker_id"), UUID.class);
    private static final org.jooq.Field<UUID> SITE_ID = DSL.field(DSL.name("site_id"), UUID.class);
    private static final org.jooq.Field<java.time.OffsetDateTime> PRESENTED_AT =
            DSL.field(DSL.name("presented_at"), java.time.OffsetDateTime.class);

    private final DSLContext dsl;

    public PassPresentationRepository(DSLContext dsl) {
        this.dsl = dsl;
    }

    /**
     * Проверяет, предъявлялся ли пропуск с таким номером.
     *
     * @param nonce номер выдачи
     * @return true, если пропуск уже принимался
     */
    public boolean presented(UUID nonce) {
        return dsl.fetchExists(dsl.selectFrom(PASS_PRESENTATIONS).where(NONCE.eq(nonce)));
    }

    /**
     * Записывает факт предъявления.
     *
     * @param nonce номер выдачи
     * @param workerId владелец
     * @param siteId площадка
     * @param now серверное время
     */
    public void record(UUID nonce, UUID workerId, UUID siteId, Instant now) {
        dsl.insertInto(PASS_PRESENTATIONS)
                .set(NONCE, nonce)
                .set(WORKER_ID, workerId)
                .set(SITE_ID, siteId)
                .set(PRESENTED_AT, now.atOffset(ZoneOffset.UTC))
                .execute();
    }
}
