package ru.proxodnaya.people.features.pass.command.service;

import java.nio.charset.StandardCharsets;
import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import ru.proxodnaya.people.features.pass.command.repository.PassPresentationRepository;
import ru.proxodnaya.people.features.pass.model.PassDecision;
import ru.proxodnaya.people.features.pass.model.PassPayload;

/**
 * Выдача и проверка QR-пропусков.
 */
@Service
public class PassService {

    private final PassPresentationRepository presentations;
    private final Clock clock;
    private final byte[] secret;
    private final Duration ttl;

    public PassService(PassPresentationRepository presentations, Clock clock,
                       @Value("${passes.secret}") String secret,
                       @Value("${passes.ttl:PT12H}") Duration ttl) {
        this.presentations = presentations;
        this.clock = clock;
        this.secret = secret.getBytes(StandardCharsets.UTF_8);
        this.ttl = ttl;
    }

    /**
     * Выдаёт новый пропуск рабочему.
     *
     * @param workerId рабочий
     * @param siteId площадка
     * @return строка для QR и срок окончания
     */
    public IssuedPass issue(UUID workerId, UUID siteId) {
        Instant now = clock.instant();
        PassPayload payload = new PassPayload(workerId, siteId, now, now.plus(ttl), UUID.randomUUID());
        return new IssuedPass(payload.encode(secret), payload.expiresAt());
    }

    /**
     * Проверяет предъявленный пропуск: формат, подпись, срок и повтор.
     *
     * @param encoded содержимое QR
     * @return решение и пропуск, если он разобрался
     */
    @Transactional
    public Verification verify(String encoded) {
        PassPayload payload = PassPayload.decode(encoded, secret);
        if (payload == null) {
            boolean shaped = encoded.chars().anyMatch(symbol -> symbol == '.');
            return new Verification(shaped ? PassDecision.BAD_SIGNATURE : PassDecision.MALFORMED, null);
        }
        PassDecision decision = stateOf(payload);
        if (decision == PassDecision.VALID) {
            presentations.record(payload.nonce(), payload.workerId(), payload.siteId(), clock.instant());
        }
        return new Verification(decision, payload);
    }

    private PassDecision stateOf(PassPayload payload) {
        Instant now = clock.instant();
        if (now.isBefore(payload.issuedAt())) {
            return PassDecision.NOT_STARTED;
        }
        if (!now.isBefore(payload.expiresAt())) {
            return PassDecision.EXPIRED;
        }
        return presentations.presented(payload.nonce()) ? PassDecision.REPLAYED : PassDecision.VALID;
    }

    /**
     * Выданный пропуск.
     *
     * @param qr содержимое QR
     * @param expiresAt конец действия
     */
    public record IssuedPass(String qr, Instant expiresAt) {
    }

    /**
     * Итог проверки.
     *
     * @param decision решение
     * @param payload пропуск, если разобран
     */
    public record Verification(PassDecision decision, PassPayload payload) {
    }
}
