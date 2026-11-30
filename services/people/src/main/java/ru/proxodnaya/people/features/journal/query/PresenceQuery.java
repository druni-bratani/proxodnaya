package ru.proxodnaya.people.features.journal.query;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.List;
import java.util.UUID;

import org.jooq.DSLContext;
import org.jooq.impl.DSL;
import org.springframework.stereotype.Component;

/**
 * Кто сейчас на площадке: входы без парного выхода.
 */
@Component
public class PresenceQuery {

    private final DSLContext dsl;

    public PresenceQuery(DSLContext dsl) {
        this.dsl = dsl;
    }

    /**
     * Считает присутствующих на площадке.
     *
     * @param siteId площадка
     * @param since начало суток
     * @return идентификаторы рабочих
     */
    public List<UUID> present(UUID siteId, Instant since) {
        var events = DSL.table(DSL.name("passage_events"));
        var worker = DSL.field(DSL.name("worker_id"), UUID.class);
        var site = DSL.field(DSL.name("site_id"), UUID.class);
        var kind = DSL.field(DSL.name("kind"), String.class);
        var happened = DSL.field(DSL.name("happened_at"), OffsetDateTime.class);
        return dsl.select(worker)
                .from(events)
                .where(site.eq(siteId).and(happened.ge(since.atOffset(ZoneOffset.UTC))).and(worker.isNotNull()))
                .groupBy(worker)
                .having(DSL.sum(DSL.when(kind.eq("ENTRY"), 1).plus(DSL.when(kind.eq("EXIT"), -1))
                        .coerce(Integer.class)).gt(BigDecimal.ZERO))
                .fetch(worker);
    }
}
