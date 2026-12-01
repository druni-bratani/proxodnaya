package ru.proxodnaya.people.api.controller.impl;

import java.util.UUID;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import ru.proxodnaya.people.features.pass.command.service.PassageDecisionService;

/**
 * Сквозной сценарий прохода для киоска.
 */
@RestController
public class PassageController {

    private final PassageDecisionService service;

    public PassageController(PassageDecisionService service) {
        this.service = service;
    }

    /**
     * Принимает решение о проходе.
     *
     * @param request QR и кадр
     * @return решение сервера
     */
    @PostMapping("/internal/passage/decide")
    @PreAuthorize("hasRole('SVC_KIOSK')")
    public PassageRs decide(@RequestBody PassageRq request) {
        PassageDecisionService.PassageResult result = service.decide(request.qr(), request.frame(), request.siteId());
        return new PassageRs(result.allowed(), result.reason(), result.workerId());
    }

    /**
     * Запрос решения от киоска.
     *
     * @param qr содержимое QR
     * @param frame кадр в base64
     * @param siteId площадка
     */
    public record PassageRq(@NotBlank String qr, @NotBlank String frame, @NotNull UUID siteId) {
    }

    /**
     * Решение для экрана киоска.
     *
     * @param allowed проход разрешён
     * @param reason причина
     * @param workerId рабочий
     */
    public record PassageRs(boolean allowed, String reason, UUID workerId) {
    }
}
