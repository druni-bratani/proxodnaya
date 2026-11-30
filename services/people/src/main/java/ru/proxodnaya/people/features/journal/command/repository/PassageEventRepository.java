package ru.proxodnaya.people.features.journal.command.repository;

import java.time.Instant;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.List;
import java.util.UUID;

import org.jooq.DSLContext;
import org.jooq.Field;
import org.jooq.Table;
import org.jooq.impl.DSL;
import org.springframework.stereotype.Repository;

import ru.proxodnaya.people.features.journal.model.PassageEvent;

/**
 * Журнал событий входа, выхода и отказов. Только добавление — записи не редактируются.
 */
@Repository
public class PassageEventRepository {

    private static final Table<?> PASSAGE_EVENTS = DSL.table(DSL.name("passage_events"));
    private static final Field<UUID> WORKER_ID = DSL.field(DSL.name("worker_id"), UUID.class);
    private static final Field<UUID> SITE_ID = DSL.field(DSL.name("site_id"), UUID.class);
    private static final Field<String> KIND = DSL.field(DSL.name("kind"), String.class);
    private static final Field<String> REASON = DSL.field(DSL.name("reason"), String.class);
    private static final Field<OffsetDateTime> HAPPENED_AT = DSL.field(DSL.name("happened_at"), OffsetDateTime.class);

    private final DSLContext dsl;

    public PassageEventRepository(DSLContext dsl) {
        this.dsl = dsl;
    }

    /**
     * Записывает событие.
     *
     * @param event событие
     */
    public void append(PassageEvent event) {
        dsl.insertInto(PASSAGE_EVENTS)
                .set(WORKER_ID, event.workerId())
                .set(SITE_ID, event.siteId())
                .set(KIND, event.kind().name())
                .set(REASON, event.reason())
                .set(HAPPENED_AT, event.happenedAt().atOffset(ZoneOffset.UTC))
                .execute();
    }

    /**
     * Читает события рабочего за период, новые первыми.
     *
     * @param workerId рабочий
     * @param from начало периода
     * @param until конец периода
     * @return события
     */
    public List<PassageEvent> ofWorker(UUID workerId, Instant from, Instant until) {
        return dsl.select(SITE_ID, KIND, REASON, HAPPENED_AT)
                .from(PASSAGE_EVENTS)
                .where(WORKER_ID.eq(workerId)
                        .and(HAPPENED_AT.ge(from.atOffset(ZoneOffset.UTC)))
                        .and(HAPPENED_AT.lt(until.atOffset(ZoneOffset.UTC))))
                .orderBy(HAPPENED_AT.desc())
                .fetch(row -> new PassageEvent(workerId, row.value1(),
                        PassageEvent.Kind.valueOf(row.value2()), row.value3(), row.value4().toInstant()));
    }
}
