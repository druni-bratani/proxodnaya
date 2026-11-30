package ru.proxodnaya.people.features.journal.command.repository;

import java.time.Instant;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.List;
import java.util.UUID;

import org.jooq.DSLContext;
import org.jooq.impl.DSL;
import org.springframework.stereotype.Repository;

import ru.proxodnaya.people.features.journal.model.PassageEvent;

/**
 * Журнал событий входа, выхода и отказов. Только добавление — записи не редактируются.
 */
@Repository
public class PassageEventRepository {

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
        dsl.insertInto(DSL.table(DSL.name("passage_events")))
                .set(DSL.field(DSL.name("worker_id"), UUID.class), event.workerId())
                .set(DSL.field(DSL.name("site_id"), UUID.class), event.siteId())
                .set(DSL.field(DSL.name("kind"), String.class), event.kind().name())
                .set(DSL.field(DSL.name("reason"), String.class), event.reason())
                .set(DSL.field(DSL.name("happened_at"), OffsetDateTime.class), event.happenedAt().atOffset(ZoneOffset.UTC))
                .execute();
    }

    /**
     * Читает события рабочего за период, новые первыми.
     *
     * @param workerId рабочий
     * @param from начало периода
     * @param to конец периода
     * @return события
     */
    public List<PassageEvent> ofWorker(UUID workerId, Instant from, Instant to) {
        var happened = DSL.field(DSL.name("happened_at"), OffsetDateTime.class);
        return dsl.select(DSL.field(DSL.name("site_id"), UUID.class),
                        DSL.field(DSL.name("kind"), String.class),
                        DSL.field(DSL.name("reason"), String.class), happened)
                .from(DSL.table(DSL.name("passage_events")))
                .where(DSL.field(DSL.name("worker_id"), UUID.class).eq(workerId)
                        .and(happened.ge(from.atOffset(ZoneOffset.UTC)))
                        .and(happened.lt(to.atOffset(ZoneOffset.UTC))))
                .orderBy(happened.desc())
                .fetch(row -> new PassageEvent(workerId, row.value1(),
                        PassageEvent.Kind.valueOf(row.value2()), row.value3(), row.value4().toInstant()));
    }
}
