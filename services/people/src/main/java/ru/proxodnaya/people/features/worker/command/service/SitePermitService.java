package ru.proxodnaya.people.features.worker.command.service;

import java.time.Clock;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import ru.proxodnaya.common.exception.DomainException;
import ru.proxodnaya.common.exception.ErrorCode;
import ru.proxodnaya.people.features.worker.command.repository.SitePermitRepository;
import ru.proxodnaya.people.features.worker.command.repository.WorkerRepository;
import ru.proxodnaya.people.features.worker.model.SitePermit;
import ru.proxodnaya.people.features.worker.model.SitePermit.Decision;
import ru.proxodnaya.people.shared.WorkerStatus;

/**
 * Серверная проверка допуска к площадке.
 */
@Service
public class SitePermitService {

    private final WorkerRepository workers;
    private final SitePermitRepository permits;
    private final Clock clock;

    public SitePermitService(WorkerRepository workers, SitePermitRepository permits, Clock clock) {
        this.workers = workers;
        this.permits = permits;
        this.clock = clock;
    }

    /**
     * Назначает срок допуска.
     *
     * @param workerId рабочий
     * @param siteId площадка
     * @param permit срок
     * @param operator оператор
     * @throws DomainException если срок задан неверно
     */
    @Transactional
    public void grant(UUID workerId, UUID siteId, SitePermit permit, String operator) {
        if (!permit.endsAt().isAfter(permit.startsAt())) {
            throw new DomainException(ErrorCode.VALIDATION_ERROR, "Окончание должно быть позже начала допуска");
        }
        lockWorker(workerId);
        permits.append(workerId, siteId, permit, clock.instant(), operator);
    }

    /**
     * Отзывает действующую запись допуска.
     *
     * @param workerId рабочий
     * @param siteId площадка
     * @param operator оператор
     */
    @Transactional
    public void revoke(UUID workerId, UUID siteId, String operator) {
        lockWorker(workerId);
        permits.current(workerId, siteId).filter(permit -> !permit.revoked())
                .ifPresent(permit -> permits.append(workerId, siteId,
                        new SitePermit(permit.startsAt(), permit.endsAt(), true), clock.instant(), operator));
    }

    /**
     * Проверяет статус рабочего и срок допуска.
     *
     * @param workerId рабочий
     * @param siteId площадка
     * @return решение по допуску
     */
    @Transactional
    public Decision decide(UUID workerId, UUID siteId) {
        return workers.lock(workerId).map(worker -> worker.status() != WorkerStatus.ACTIVE
                ? Decision.WORKER_BLOCKED
                : permits.current(workerId, siteId).map(permit -> permit.decisionAt(clock.instant()))
                        .orElse(Decision.ACCESS_MISSING)).orElse(Decision.WORKER_NOT_FOUND);
    }

    private void lockWorker(UUID id) {
        workers.lock(id).orElseThrow(() -> new DomainException(ErrorCode.WORKER_NOT_FOUND, "Рабочий не найден"));
    }
}
