package ru.proxodnaya.people.api.controller.impl;

import java.time.Instant;
import java.util.UUID;

import jakarta.validation.constraints.NotBlank;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import ru.proxodnaya.people.features.pass.command.service.PassService;
import ru.proxodnaya.people.features.pass.model.PassDecision;

/**
 * Выдача QR-пропусков рабочим и проверка для сервиса прохода.
 */
@RestController
public class PassController {

    private final PassService service;

    public PassController(PassService service) {
        this.service = service;
    }

    /**
     * Выдаёт пропуск рабочему на площадку.
     *
     * @param workerId рабочий
     * @param siteId площадка
     * @return содержимое QR и срок
     */
    @PostMapping("/api/v1/workers/{workerId}/passes/{siteId}")
    @PreAuthorize("hasAnyRole('ADMIN','WORKER')")
    public IssuedPassRs issue(@PathVariable UUID workerId, @PathVariable UUID siteId) {
        PassService.IssuedPass pass = service.issue(workerId, siteId);
        return new IssuedPassRs(pass.qr(), pass.expiresAt());
    }

    /**
     * Проверяет предъявленный QR.
     *
     * @param request содержимое QR
     * @return решение сервера
     */
    @PostMapping("/internal/passes/verify")
    @PreAuthorize("hasRole('SVC_ACCESS')")
    public VerificationRs verify(@RequestBody VerifyRq request) {
        PassService.Verification result = service.verify(request.qr());
        UUID workerId = result.payload() == null ? null : result.payload().workerId();
        return new VerificationRs(result.decision() == PassDecision.VALID, result.decision(), workerId);
    }

    /**
     * Запрос проверки.
     *
     * @param qr содержимое QR
     */
    public record VerifyRq(@NotBlank String qr) {
    }

    /**
     * Выданный пропуск.
     *
     * @param qr содержимое QR
     * @param expiresAt конец действия
     */
    public record IssuedPassRs(String qr, Instant expiresAt) {
    }

    /**
     * Решение по предъявленному пропуску.
     *
     * @param valid проход разрешён пропуском
     * @param decision причина
     * @param workerId владелец
     */
    public record VerificationRs(boolean valid, PassDecision decision, UUID workerId) {
    }
}
