package ru.proxodnaya.people.units;

import java.time.Duration;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

import org.junit.jupiter.api.Test;

import ru.proxodnaya.people.features.shift.model.ShiftAssignment;
import ru.proxodnaya.people.features.shift.model.WorkedTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class WorkedTimeTest {

    private final ShiftAssignment day = new ShiftAssignment(new ShiftAssignment.ShiftId(UUID.randomUUID()),
            Instant.parse("2026-12-01T08:00:00Z"), Instant.parse("2026-12-01T20:00:00Z"));

    @Test
    void clipsToShiftBounds() {
        var result = WorkedTime.within(day, List.of(
                new WorkedTime.Interval(Instant.parse("2026-12-01T07:50:00Z"), Instant.parse("2026-12-01T20:10:00Z"))));
        assertEquals(Duration.ofHours(12), result.duration());
        assertFalse(result.incomplete());
    }

    @Test
    void nightShiftAcrossMidnight() {
        ShiftAssignment night = new ShiftAssignment(new ShiftAssignment.ShiftId(UUID.randomUUID()),
                Instant.parse("2026-12-01T20:00:00Z"), Instant.parse("2026-12-02T08:00:00Z"));
        var result = WorkedTime.within(night, List.of(
                new WorkedTime.Interval(Instant.parse("2026-12-01T20:05:00Z"), Instant.parse("2026-12-02T07:30:00Z"))));
        assertEquals(Duration.ofHours(11).plusMinutes(25), result.duration());
    }

    @Test
    void outsideShiftIgnored() {
        var result = WorkedTime.within(day, List.of(
                new WorkedTime.Interval(Instant.parse("2026-12-01T21:00:00Z"), Instant.parse("2026-12-01T22:00:00Z"))));
        assertEquals(Duration.ZERO, result.duration());
    }

    @Test
    void missingExitMarkedIncomplete() {
        var result = WorkedTime.within(day, List.of(
                new WorkedTime.Interval(Instant.parse("2026-12-01T09:00:00Z"), null)));
        assertTrue(result.incomplete());
        assertEquals(Duration.ZERO, result.duration());
    }

    @Test
    void severalIntervalsSum() {
        var result = WorkedTime.within(day, List.of(
                new WorkedTime.Interval(Instant.parse("2026-12-01T08:00:00Z"), Instant.parse("2026-12-01T13:00:00Z")),
                new WorkedTime.Interval(Instant.parse("2026-12-01T14:00:00Z"), Instant.parse("2026-12-01T20:00:00Z"))));
        assertEquals(Duration.ofHours(11), result.duration());
    }
}
