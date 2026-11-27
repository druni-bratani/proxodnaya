package ru.proxodnaya.people.features.pass.face;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

/**
 * HTTP-клиент сервиса сверки лица по контракту docs/java-cv-contract.md.
 */
@Component
@Profile("!stub-cv")
public class HttpFaceVerificationClient implements FaceVerificationClient {

    private final RestClient http;

    public HttpFaceVerificationClient(RestClient.Builder builder,
                                      @Value("${face.base-url:http://face:8090}") String baseUrl) {
        this.http = builder.baseUrl(baseUrl).build();
    }

    @Override
    public FaceAnswer verify(UUID workerId, String frame, String challenge) {
        return http.post()
                .uri("/internal/face/verify")
                .body(new FaceVerifyRq(workerId, new String[] { frame }, challenge))
                .retrieve()
                .body(FaceAnswer.class);
    }

    /**
     * Запрос сверки по контракту.
     *
     * @param workerId рабочий
     * @param frames кадры в base64
     * @param challenge сценарий живости
     */
    public record FaceVerifyRq(UUID workerId, String[] frames, String challenge) {
    }
}
