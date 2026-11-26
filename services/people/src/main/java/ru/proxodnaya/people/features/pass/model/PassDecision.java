package ru.proxodnaya.people.features.pass.model;

/**
 * Результат проверки QR-пропуска.
 */
public enum PassDecision {
    VALID,
    MALFORMED,
    BAD_SIGNATURE,
    NOT_STARTED,
    EXPIRED,
    REPLAYED
}
