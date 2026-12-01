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
        var table = DSL.table(DSL.name("shift_assignments"));
        return dsl.select(DSL.field(DSL.name("shift_id"), UUID.class),
                        DSL.field(DSL.name("starts_at"), OffsetDateTime.class),
                        DSL.field(DSL.name("ends_at"), OffsetDateTime.class))
                .from(table)
                .where(DSL.field(DSL.name("worker_id"), UUID.class).eq(workerId))
                .fetch(row -> new ShiftAssignment(new ShiftAssignment.UUID(row.value1()),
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
        dsl.insertInto(DSL.table(DSL.name("shift_assignments")))
                .set(DSL.field(DSL.name("worker_id"), UUID.class), workerId)
                .set(DSL.field(DSL.name("shift_id"), UUID.class), assignment.shiftId().value())
                .set(DSL.field(DSL.name("starts_at"), OffsetDateTime.class), assignment.startsAt().atOffset(ZoneOffset.UTC))
                .set(DSL.field(DSL.name("ends_at"), OffsetDateTime.class), assignment.endsAt().atOffset(ZoneOffset.UTC))
                .set(DSL.field(DSL.name("assigned_at"), OffsetDateTime.class), now.atOffset(ZoneOffset.UTC))
                .set(DSL.field(DSL.name("assigned_by"), String.class), operator)
                .execute();
    }
}
