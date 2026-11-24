package ru.proxodnaya.people.api.controller.impl;

import java.security.Principal;
import java.time.Instant;
import java.util.UUID;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import ru.proxodnaya.people.features.worker.command.service.SitePermitService;
import ru.proxodnaya.people.features.worker.model.SitePermit;
import ru.proxodnaya.people.features.worker.model.SitePermit.Decision;

/**
 * Управление допуском к площадке и проверка для сервиса прохода.
 */
@RestController
public class SitePermitController {

    private static final String PERMIT = "/api/v1/workers/{workerId}/access/{siteId}";

    private final SitePermitService service;

    public SitePermitController(SitePermitService service) {
        this.service = service;
    }

    /**
     * Назначает допуск администратором.
     *
     * @param workerId рабочий
     * @param siteId площадка
     * @param request срок
     * @param operator вошедший администратор
     */
    @PutMapping(PERMIT)
    @PreAuthorize("hasRole('ADMIN')")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void grant(@PathVariable UUID workerId, @PathVariable UUID siteId,
                      @Valid @RequestBody PermitRq request, Principal operator) {
        service.grant(workerId, siteId, new SitePermit(request.startsAt(), request.endsAt(), false), operator.getName());
    }

    /**
     * Отзывает допуск администратором.
     *
     * @param workerId рабочий
     * @param siteId площадка
     * @param operator вошедший администратор
     */
    @DeleteMapping(PERMIT)
    @PreAuthorize("hasRole('ADMIN')")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void revoke(@PathVariable UUID workerId, @PathVariable UUID siteId, Principal operator) {
        service.revoke(workerId, siteId, operator.getName());
    }

    /**
     * Выполняет проверку для сервиса прохода.
     *
     * @param workerId рабочий
     * @param siteId площадка
     * @return результат проверки
     */
    @GetMapping("/internal/people/workers/{workerId}/access/{siteId}")
    @PreAuthorize("hasRole('SVC_ACCESS')")
    public AccessDecisionRs decide(@PathVariable UUID workerId, @PathVariable UUID siteId) {
        Decision decision = service.decide(workerId, siteId);
        return new AccessDecisionRs(decision == Decision.ALLOWED, decision);
    }

    /**
     * Период действия допуска.
     *
     * @param startsAt начало включительно
     * @param endsAt окончание исключительно
     */
    public record PermitRq(@NotNull Instant startsAt, @NotNull Instant endsAt) {
    }

    /**
     * Результат проверки без деталей карточки рабочего.
     *
     * @param allowed есть допуск к площадке
     * @param code причина
     */
    public record AccessDecisionRs(boolean allowed, Decision code) {
    }
}
