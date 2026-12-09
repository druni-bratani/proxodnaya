package ru.proxodnaya.people.features.pass.command.service;

import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import ru.proxodnaya.people.features.pass.face.FaceVerificationClient;
import ru.proxodnaya.people.features.pass.model.PassDecision;
import ru.proxodnaya.people.features.pass.model.PassPayload;
import ru.proxodnaya.people.features.worker.command.service.SitePermitService;
import ru.proxodnaya.people.features.worker.model.SitePermit.Decision;

/**
 * Серверный сценарий принятия решения о проходе (операция 4.4.2).
 * Связывает проверку QR, допуска к площадке и сверку лица в одну цепочку:
 * каждый следующий шаг выполняется, только если предыдущий пропустил.
 */
@Service
public class PassageDecisionService {

    private final PassService passes;
    private final SitePermitService permits;
    private final FaceVerificationClient face;

    public PassageDecisionService(PassService passes, SitePermitService permits, FaceVerificationClient face) {
        this.passes = passes;
        this.permits = permits;
        this.face = face;
    }

    /**
     * Принимает решение по предъявленному пропуску и кадру с камеры.
     *
     * @param qrText содержимое QR
     * @param frame кадр в base64
     * @param siteId площадка киоска
     * @return итоговое решение и причина отказа
     */
    @Transactional
    public PassageResult decide(String qrText, String frame, UUID siteId) {
        PassService.Verification verification = passes.verify(qrText);
        if (verification.decision() != PassDecision.VALID) {
            return new PassageResult(false, "PASS_" + verification.decision().name(), null);
        }
        PassPayload payload = verification.payload();
        return decideVerified(payload, frame, siteId);
    }

    private PassageResult decideVerified(PassPayload payload, String frame, UUID siteId) {
        if (!payload.siteId().equals(siteId)) {
            return new PassageResult(false, "WRONG_SITE", payload.workerId());
        }
        Decision access = permits.decide(payload.workerId(), siteId);
        if (access != Decision.ALLOWED) {
            return new PassageResult(false, access.name(), payload.workerId());
        }
        return decideFace(payload, frame);
    }

    private String challenge() {
        String[] scenarios = {"NOD", "BLINK", "TURN_LEFT", "TURN_RIGHT"};
        int pick = (int) (System.nanoTime() % scenarios.length);
        return scenarios[Math.abs(pick)];
    }

    private PassageResult decideFace(PassPayload payload, String frame) {
        FaceVerificationClient.FaceAnswer answer = face.verify(payload.workerId(), frame, challenge());
        if (!answer.match() || !answer.liveness()) {
            return new PassageResult(false, answer.reason() == null ? "FACE_MISMATCH" : answer.reason(), payload.workerId());
        }
        return new PassageResult(true, "ALLOWED", payload.workerId());
    }

    /**
     * Итог сценария прохода.
     *
     * @param allowed проход разрешён
     * @param reason причина решения
     * @param workerId рабочий, если определён
     */
    public record PassageResult(boolean allowed, String reason, UUID workerId) {
    }
}
