package ru.proxodnaya.people.units;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.Instant;

import org.junit.jupiter.api.Test;

import ru.proxodnaya.people.features.worker.model.SitePermit;
import ru.proxodnaya.people.features.worker.model.SitePermit.Decision;

/**
 * Границы срока действия допуска.
 */
class SitePermitTest {

    @Test
    void checksInclusiveStartAndExclusiveEnd() {
        Instant start = Instant.parse("2026-11-24T10:00:00Z");
        Instant end = Instant.parse("2026-11-24T11:00:00Z");
        SitePermit permit = new SitePermit(start, end, false);
        assertThat(permit.decisionAt(start.minusNanos(1))).isEqualTo(Decision.ACCESS_NOT_STARTED);
        assertThat(permit.decisionAt(start)).isEqualTo(Decision.ALLOWED);
        assertThat(permit.decisionAt(end.minusNanos(1))).isEqualTo(Decision.ALLOWED);
        assertThat(permit.decisionAt(end)).isEqualTo(Decision.ACCESS_EXPIRED);
        assertThat(new SitePermit(start, end, true).decisionAt(start)).isEqualTo(Decision.ACCESS_REVOKED);
    }
}
