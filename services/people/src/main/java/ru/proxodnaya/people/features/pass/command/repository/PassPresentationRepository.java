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
        var table = DSL.table(DSL.name("pass_presentations"));
        var nonceField = DSL.field(DSL.name("nonce"), UUID.class);
        return dsl.fetchExists(dsl.selectFrom(table).where(nonceField.eq(nonce)));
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
        dsl.insertInto(DSL.table(DSL.name("pass_presentations")))
                .set(DSL.field(DSL.name("nonce"), UUID.class), nonce)
                .set(DSL.field(DSL.name("worker_id"), UUID.class), workerId)
                .set(DSL.field(DSL.name("site_id"), UUID.class), siteId)
                .set(DSL.field(DSL.name("presented_at"), java.time.OffsetDateTime.class), now.atOffset(ZoneOffset.UTC))
                .execute();
    }
}
