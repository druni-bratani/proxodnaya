package ru.proxodnaya.people.units;

import java.time.Instant;
import java.util.UUID;

import org.junit.jupiter.api.Test;

import ru.proxodnaya.people.features.journal.model.PassageEvent;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PassageEventTest {

    @Test
    void eventKindsCoverJournalScenarios() {
        assertEquals(3, PassageEvent.Kind.values().length);
        PassageEvent entry = new PassageEvent(UUID.randomUUID(), UUID.randomUUID(),
                PassageEvent.Kind.ENTRY, "ALLOWED", Instant.now());
        assertEquals(PassageEvent.Kind.ENTRY, entry.kind());
    }
}
