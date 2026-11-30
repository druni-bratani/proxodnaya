package ru.proxodnaya.people.features.shift.command.repository;

import java.time.Instant;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.List;
import java.util.UUID;

import org.jooq.DSLContext;
import org.jooq.impl.DSL;
import org.springframework.stereotype.Repository;

import ru.proxodnaya.people.features.shift.model.ShiftAssignment;

/**
 * Назначения смен рабочим. Таблица читается по имени без генерации jOOQ.
 */
@Repository
public class ShiftAssignmentRepository {

    private static final org.jooq.Table<?> SHIFT_ASSIGNMENTS = DSL.table(DSL.name("shift_assignments"));
    private static final org.jooq.Field<UUID> WORKER_ID = DSL.field(DSL.name("worker_id"), UUID.class);
    private static final org.jooq.Field<UUID> SHIFT_ID = DSL.field(DSL.name("shift_id"), UUID.class);
    private static final org.jooq.Field<OffsetDateTime> STARTS_AT = DSL.field(DSL.name("starts_at"), OffsetDateTime.class);
    private static final org.jooq.Field<OffsetDateTime> ENDS_AT = DSL.field(DSL.name("ends_at"), OffsetDateTime.class);
    private static final org.jooq.Field<OffsetDateTime> ASSIGNED_AT = DSL.field(DSL.name("assigned_at"), OffsetDateTime.class);
    private static final org.jooq.Field<String> ASSIGNED_BY = DSL.field(DSL.name("assigned_by"), String.class);

    private final DSLContext dsl;

    public ShiftAssignmentRepository(DSLContext dsl) {
        this.dsl = dsl;
    }

    /**
     * Читает назначения рабочего.
     *
     * @param workerId рабочий
     * @return список назначений
     */
    public List<ShiftAssignment> ofWorker(UUID workerId) {
        return dsl.select(SHIFT_ID, STARTS_AT, ENDS_AT)
                .from(SHIFT_ASSIGNMENTS)
                .where(WORKER_ID.eq(workerId))
                .fetch(row -> new ShiftAssignment(new ShiftAssignment.ShiftId(row.value1()),
                        row.value2().toInstant(), row.value3().toInstant()));
    }

    /**
     * Записывает назначение.
     *
     * @param workerId рабочий
     * @param assignment назначение
     * @param now серверное время
     * @param operator оператор
     */
    public void append(UUID workerId, ShiftAssignment assignment, Instant now, String operator) {
        dsl.insertInto(SHIFT_ASSIGNMENTS)
                .set(WORKER_ID, workerId)
                .set(SHIFT_ID, assignment.shiftId().value())
                .set(STARTS_AT, assignment.startsAt().atOffset(ZoneOffset.UTC))
                .set(ENDS_AT, assignment.endsAt().atOffset(ZoneOffset.UTC))
                .set(ASSIGNED_AT, now.atOffset(ZoneOffset.UTC))
                .set(ASSIGNED_BY, operator)
                .execute();
    }
}
