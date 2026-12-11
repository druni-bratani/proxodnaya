package ru.proxodnaya.people.api.controller.impl;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.UUID;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import ru.proxodnaya.people.features.journal.model.PassageEvent;
import ru.proxodnaya.people.features.journal.query.PresenceQuery;
import ru.proxodnaya.people.features.journal.query.SiteEventsQuery;

/**
 * Журнал и присутствие для панели администратора (операция 4.6.1).
 */
@RestController
public class JournalController {

    private static final int MAX_ROWS = 500;

    private final PresenceQuery presence;
    private final SiteEventsQuery events;

    public JournalController(PresenceQuery presence, SiteEventsQuery events) {
        this.presence = presence;
        this.events = events;
    }

    /**
     * Кто сейчас на площадке.
     *
     * @param siteId площадка
     * @return список рабочих и их число
     */
    @GetMapping("/api/v1/sites/{siteId}/presence")
    @PreAuthorize("hasRole('SVC_ADMIN')")
    public PresenceRs present(@PathVariable UUID siteId) {
        Instant dayStart = Instant.now().truncatedTo(ChronoUnit.DAYS);
        List<UUID> workers = presence.present(siteId, dayStart);
        return new PresenceRs(siteId, workers.size(), workers);
    }

    /**
     * Журнал событий площадки с фильтрами.
     *
     * @param siteId площадка
     * @param workerId фильтр по рабочему
     * @param kind фильтр по типу события
     * @param from начало периода
     * @param until конец периода
     * @return строки журнала
     */
    @GetMapping("/api/v1/sites/{siteId}/events")
    @PreAuthorize("hasRole('SVC_ADMIN')")
    public List<EventRs> journal(@PathVariable UUID siteId,
                                 @RequestParam(required = false) UUID workerId,
                                 @RequestParam(required = false) String kind,
                                 @RequestParam(required = false) Instant from,
                                 @RequestParam(required = false) Instant until) {
        Instant end = until == null ? Instant.now() : until;
        Instant start = from == null ? end.minus(1, ChronoUnit.DAYS) : from;
        return events.ofSite(siteId, workerId, kind, start, end, MAX_ROWS).stream()
                .map(JournalController::toRs)
                .toList();
    }

    private static EventRs toRs(PassageEvent event) {
        return new EventRs(event.workerId(), event.kind().name(), event.reason(), event.happenedAt());
    }

    /**
     * Сводка присутствия.
     *
     * @param siteId площадка
     * @param total число присутствующих
     * @param workers идентификаторы рабочих
     */
    public record PresenceRs(UUID siteId, int total, List<UUID> workers) {
    }

    /**
     * Строка журнала.
     *
     * @param workerId рабочий
     * @param kind тип события
     * @param reason причина
     * @param happenedAt момент
     */
    public record EventRs(UUID workerId, String kind, String reason, Instant happenedAt) {
    }
}
