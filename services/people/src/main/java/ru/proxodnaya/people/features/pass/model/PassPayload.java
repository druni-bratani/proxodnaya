package ru.proxodnaya.people.features.pass.model;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.time.Instant;
import java.util.Base64;
import java.util.UUID;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/**
 * Подписанное содержимое QR-пропуска.
 *
 * Формат строки: {@code v1.<worker>.<site>.<issued>.<expires>.<nonce>.<signature>},
 * подпись — HMAC-SHA256 в hex от первых пяти полей. Подпись не даёт рабочему
 * продлить срок или подменить владельца пропуска.
 *
 * @param workerId владелец пропуска
 * @param siteId площадка
 * @param issuedAt момент выдачи
 * @param expiresAt конец действия
 * @param nonce уникальный номер выдачи
 */
public record PassPayload(UUID workerId, UUID siteId, Instant issuedAt, Instant expiresAt, UUID nonce) {

    private static final Base64.Encoder URL_ENCODER = Base64.getUrlEncoder().withoutPadding();

    /**
     * Сериализует пропуск и подписывает ключом выдачи.
     *
     * @param secret ключ выдачи
     * @return строка для QR
     */
    public String encode(byte[] secret) {
        String body = String.join(".", "v1", workerId.toString(), siteId.toString(),
                Long.toString(issuedAt.getEpochSecond()), Long.toString(expiresAt.getEpochSecond()), nonce.toString());
        return body + "." + sign(body, secret);
    }

    /**
     * Разбирает строку из QR и проверяет подпись.
     *
     * @param encoded содержимое QR
     * @param secret ключ выдачи
     * @return пропуск или null, если формат или подпись не сошлись
     */
    public static PassPayload decode(String encoded, byte[] secret) {
        String[] parts = encoded.split("\\.");
        if (parts.length != 7 || !"v1".equals(parts[0])) {
            return null;
        }
        String body = String.join(".", parts[0], parts[1], parts[2], parts[3], parts[4], parts[5]);
        String expected = sign(body, secret);
        if (!MessageDigest.isEqual(expected.getBytes(StandardCharsets.UTF_8), parts[6].getBytes(StandardCharsets.UTF_8))) {
            return null;
        }
        try {
            return new PassPayload(UUID.fromString(parts[1]), UUID.fromString(parts[2]),
                    Instant.ofEpochSecond(Long.parseLong(parts[3])), Instant.ofEpochSecond(Long.parseLong(parts[4])),
                    UUID.fromString(parts[5]));
        } catch (IllegalArgumentException bad) {
            return null;
        }
    }

    private static String sign(String body, byte[] secret) {
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(new SecretKeySpec(secret, "HmacSHA256"));
            byte[] raw = mac.doFinal(body.getBytes(StandardCharsets.UTF_8));
            StringBuilder hex = new StringBuilder(raw.length * 2);
            for (byte b : raw) {
                hex.append(Character.forDigit((b >> 4) & 0xF, 16)).append(Character.forDigit(b & 0xF, 16));
            }
            return hex.toString();
        } catch (Exception broken) {
            throw new IllegalStateException("HMAC недоступен", broken);
        }
    }
}
