package ru.proxodnaya.people.units;

import java.util.UUID;

import org.junit.jupiter.api.Test;

import ru.proxodnaya.people.features.pass.face.StubFaceVerificationClient;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class StubFaceClientTest {

    private final StubFaceVerificationClient client = new StubFaceVerificationClient();

    @Test
    void acceptsRegularFrame() {
        assertTrue(client.verify(UUID.randomUUID(), "frame-data", "NOD").match());
    }

    @Test
    void rejectsMarkedFrame() {
        assertFalse(client.verify(UUID.randomUUID(), "reject:anything", "NOD").match());
    }
}
