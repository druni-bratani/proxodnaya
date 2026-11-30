package ru.proxodnaya.people.units;

import java.time.Instant;
import java.util.UUID;

import org.junit.jupiter.api.Test;

import ru.proxodnaya.people.features.shift.model.ShiftAssignment;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ShiftAssignmentTest {

    private final ShiftAssignment day = new ShiftAssignment(new ShiftAssignment.ShiftId(UUID.randomUUID()),
            Instant.parse("2026-12-01T08:00:00Z"), Instant.parse("2026-12-01T20:00:00Z"));

    @Test
    void overnightShiftWellFormed() {
        ShiftAssignment night = new ShiftAssignment(new ShiftAssignment.ShiftId(UUID.randomUUID()),
                Instant.parse("2026-12-01T20:00:00Z"), Instant.parse("2026-12-02T08:00:00Z"));
        assertTrue(night.wellFormed());
    }

    @Test
    void invertedRejected() {
        ShiftAssignment broken = new ShiftAssignment(new ShiftAssignment.ShiftId(UUID.randomUUID()),
                Instant.parse("2026-12-01T20:00:00Z"), Instant.parse("2026-12-01T08:00:00Z"));
        assertFalse(broken.wellFormed());
    }

    @Test
    void overlapDetection() {
        ShiftAssignment overlap = new ShiftAssignment(new ShiftAssignment.ShiftId(UUID.randomUUID()),
                Instant.parse("2026-12-01T19:00:00Z"), Instant.parse("2026-12-02T07:00:00Z"));
        ShiftAssignment separate = new ShiftAssignment(new ShiftAssignment.ShiftId(UUID.randomUUID()),
                Instant.parse("2026-12-02T08:00:00Z"), Instant.parse("2026-12-02T20:00:00Z"));
        assertTrue(day.overlaps(overlap));
        assertFalse(day.overlaps(separate));
    }

    @Test
    void touchingShiftsDoNotOverlap() {
        ShiftAssignment next = new ShiftAssignment(new ShiftAssignment.ShiftId(UUID.randomUUID()),
                Instant.parse("2026-12-01T20:00:00Z"), Instant.parse("2026-12-02T08:00:00Z"));
        assertFalse(day.overlaps(next));
    }
}
