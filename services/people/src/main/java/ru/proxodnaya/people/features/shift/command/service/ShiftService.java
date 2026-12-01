package ru.proxodnaya.people.features.shift.command.service;

import java.time.Clock;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import ru.proxodnaya.common.exception.DomainException;
import ru.proxodnaya.common.exception.ErrorCode;
import ru.proxodnaya.people.features.shift.command.repository.ShiftAssignmentRepository;
import ru.proxodnaya.people.features.shift.model.ShiftAssignment;

/**
 * Назначение смен рабочим с проверкой пересечений.
 */
@Service
public class ShiftService {

    private final ShiftAssignmentRepository assignments;
    private final Clock clock;

    public ShiftService(ShiftAssignmentRepository assignments, Clock clock) {
        this.assignments = assignments;
        this.clock = clock;
    }

    /**
     * Назначает смену рабочему.
     *
     * @param workerId рабочий
     * @param assignment назначение
     * @param operator оператор
     * @throws DomainException если интервал неверен или пересекается с другим назначением
     */
    @Transactional
    public void assign(UUID workerId, ShiftAssignment assignment, String operator) {
        if (!assignment.wellFormed()) {
            throw new DomainException(ErrorCode.VALIDATION_ERROR, "Окончание смены должно быть позже начала");
        }
        boolean overlap = assignments.ofWorker(workerId).stream().anyMatch(assignment::overlaps);
        if (overlap) {
            throw new DomainException(ErrorCode.VALIDATION_ERROR, "Смена пересекается с уже назначенной");
        }
        assignments.append(workerId, assignment, clock.instant(), operator);
    }
}
