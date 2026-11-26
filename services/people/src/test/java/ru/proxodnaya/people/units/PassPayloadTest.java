package ru.proxodnaya.people.units;

import java.time.Instant;
import java.util.UUID;

import org.junit.jupiter.api.Test;

import ru.proxodnaya.people.features.pass.model.PassPayload;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class PassPayloadTest {

    private final byte[] secret = "test-secret".getBytes();
    private final PassPayload payload = new PassPayload(UUID.randomUUID(), UUID.randomUUID(),
            Instant.ofEpochSecond(1_700_000_000), Instant.ofEpochSecond(1_700_043_200), UUID.randomUUID());

    @Test
    void roundTrip() {
        String encoded = payload.encode(secret);
        assertEquals(payload, PassPayload.decode(encoded, secret));
    }

    @Test
    void wrongSecretRejected() {
        String encoded = payload.encode(secret);
        assertNull(PassPayload.decode(encoded, "other".getBytes()));
    }

    @Test
    void tamperingRejected() {
        String encoded = payload.encode(secret);
        String[] parts = encoded.split("\\.");
        parts[4] = Long.toString(1_800_000_000L);
        assertNull(PassPayload.decode(String.join(".", parts), secret));
    }

    @Test
    void malformedRejected() {
        assertNull(PassPayload.decode("not-a-pass", secret));
        assertNull(PassPayload.decode("v1.2.3", secret));
    }

    @Test
    void distinctNonces() {
        PassPayload other = new PassPayload(payload.workerId(), payload.siteId(), payload.issuedAt(),
                payload.expiresAt(), UUID.randomUUID());
        assertNotEquals(payload.encode(secret), other.encode(secret));
    }
}
