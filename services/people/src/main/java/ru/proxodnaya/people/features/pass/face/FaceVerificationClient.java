package ru.proxodnaya.people.features.pass.face;

import java.util.UUID;

/**
 * Клиент CV-сервиса сверки лица. Контракт зафиксирован в docs/java-cv-contract.md:
 * сервис people не знает устройство модели, только запрос и решение.
 */
public interface FaceVerificationClient {

    /**
     * Сверяет кадр с эталоном рабочего и проверяет живость.
     *
     * @param workerId рабочий
     * @param frame кадр в base64
     * @param challenge сценарий живости
     * @return решение CV
     */
    FaceAnswer verify(UUID workerId, String frame, String challenge);

    /**
     * Решение CV-сервиса.
     *
     * @param match лицо совпало с эталоном
     * @param liveness живость подтверждена
     * @param reason причина отказа, если есть
     */
    record FaceAnswer(boolean match, boolean liveness, String reason) {
    }
}
