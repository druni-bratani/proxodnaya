package ru.proxodnaya.people.units;

import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.UUID;

import org.junit.jupiter.api.Test;

import ru.proxodnaya.people.features.pass.command.service.PassageDecisionService;
import ru.proxodnaya.people.features.pass.command.service.PassService;
import ru.proxodnaya.people.features.pass.command.repository.PassPresentationRepository;
import ru.proxodnaya.people.features.pass.face.StubFaceVerificationClient;
import ru.proxodnaya.people.features.worker.command.service.SitePermitService;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class PassageDecisionTest {

    private final PassPresentationRepository presentations = mock(PassPresentationRepository.class);
    private final SitePermitService permits = mock(SitePermitService.class);
    private final Clock clock = Clock.fixed(Instant.ofEpochSecond(1_700_000_000), ZoneOffset.UTC);
    private final PassService passes = new PassService(presentations, clock, "test-secret", java.time.Duration.ofHours(12));
    private final PassageDecisionService decisions = new PassageDecisionService(passes, permits, new StubFaceVerificationClient());

    @Test
    void malformedQrRejected() {
        PassageDecisionService.PassageResult result = decisions.decide("junk", "frame", UUID.randomUUID());
        assertFalse(result.allowed());
        assertEquals("PASS_MALFORMED", result.reason());
    }

    @Test
    void wrongSiteRejected() {
        UUID site = UUID.randomUUID();
        String qrText = passes.issue(UUID.randomUUID(), site).qr();
        PassageDecisionService.PassageResult result = decisions.decide(qrText, "frame", UUID.randomUUID());
        assertFalse(result.allowed());
        assertEquals("WRONG_SITE", result.reason());
    }

    @Test
    void happyPathAllowed() {
        UUID site = UUID.randomUUID();
        UUID worker = UUID.randomUUID();
        when(permits.decide(any(), any())).thenReturn(ru.proxodnaya.people.features.worker.model.SitePermit.Decision.ALLOWED);
        String qrText = passes.issue(worker, site).qr();
        PassageDecisionService.PassageResult result = decisions.decide(qrText, "frame", site);
        assertEquals("ALLOWED", result.reason());
        assertEquals(worker, result.workerId());
    }

    @Test
    void faceMismatchRejected() {
        UUID site = UUID.randomUUID();
        when(permits.decide(any(), any())).thenReturn(ru.proxodnaya.people.features.worker.model.SitePermit.Decision.ALLOWED);
        String qrText = passes.issue(UUID.randomUUID(), site).qr();
        PassageDecisionService.PassageResult result = decisions.decide(qrText, "reject:spoof", site);
        assertFalse(result.allowed());
        assertEquals("FACE_MISMATCH", result.reason());
    }
}
