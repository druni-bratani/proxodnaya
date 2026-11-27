package ru.proxodnaya.people.features.pass.face;

import java.util.UUID;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

/**
 * Заглушка CV-сервиса для разработки серверного сценария без модели.
 * Совпадение и живость подтверждаются всегда, кроме кадра-отказа,
 * чтобы сценарии отказа тоже прогонялись (риск Т2, план уклонения).
 */
@Component
@Profile("stub-cv")
public class StubFaceVerificationClient implements FaceVerificationClient {

    @Override
    public FaceAnswer verify(UUID workerId, String frame, String challenge) {
        if (frame != null && frame.startsWith("reject:")) {
            return new FaceAnswer(false, false, "FACE_MISMATCH");
        }
        return new FaceAnswer(true, true, null);
    }
}
