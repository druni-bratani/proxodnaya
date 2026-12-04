package ru.proxodnaya.people.features.journal.query;

import java.time.Instant;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.List;
import java.util.UUID;

import org.jooq.DSLContext;
import org.jooq.Field;
import org.jooq.Table;
import org.jooq.impl.DSL;
import org.springframework.stereotype.Component;

import ru.proxodnaya.people.features.journal.model.PassageEvent;

/**
 * Выборка журнала событий по площадке для панели администратора (операция 4.6.1).
 * Поддерживает фильтры по рабочему, типу события и периоду — они же в журнале панели.
 */
@Component
public class SiteEventsQuery {

    private static final Table<?> PASSAGE_EVENTS = DSL.table(DSL.name("passage_events"));
    private static final Field<UUID> WORKER_ID = DSL.field(DSL.name("worker_id"), UUID.class);
    private static final Field<UUID> SITE_ID = DSL.field(DSL.name("site_id"), UUID.class);
    private static final Field<String> KIND = DSL.field(DSL.name("kind"), String.class);
    private static final Field<String> REASON = DSL.field(DSL.name("reason"), String.class);
    private static final Field<OffsetDateTime> HAPPENED_AT = DSL.field(DSL.name("happened_at"), OffsetDateTime.class);

    private final DSLContext dsl;

    public SiteEventsQuery(DSLContext dsl) {
        this.dsl = dsl;
    }

    /**
     * Читает события площадки за период, новые первыми.
     *
     * @param siteId площадка
     * @param workerId рабочий или null — все рабочие
     * @param kind тип события или null — все типы
     * @param from начало периода
     * @param until конец периода
     * @param limit максимум строк
     * @return события журнала
     */
    public List<PassageEvent> ofSite(UUID siteId, UUID workerId, String kind, Instant from, Instant until, int limit) {
        var condition = SITE_ID.eq(siteId)
                .and(HAPPENED_AT.ge(from.atOffset(ZoneOffset.UTC)))
                .and(HAPPENED_AT.lt(until.atOffset(ZoneOffset.UTC)));
        if (workerId != null) {
            condition = condition.and(WORKER_ID.eq(workerId));
        }
        if (kind != null) {
            condition = condition.and(KIND.eq(kind));
        }
        return dsl.select(WORKER_ID, KIND, REASON, HAPPENED_AT)
                .from(PASSAGE_EVENTS)
                .where(condition)
                .orderBy(HAPPENED_AT.desc())
                .limit(limit)
                .fetch(row -> new PassageEvent(row.value1(), siteId,
                        PassageEvent.Kind.valueOf(row.value2()), row.value3(), row.value4().toInstant()));
    }
}
