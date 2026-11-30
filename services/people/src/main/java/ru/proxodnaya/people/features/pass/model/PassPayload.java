package ru.proxodnaya.people.features.pass.model;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.time.Instant;
import java.util.UUID;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/**
 * Подписанное содержимое QR-пропуска.
 *
 * <p>Формат строки: {@code v1.<worker>.<site>.<issued>.<expires>.<nonce>.<signature>},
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

    private static final String VERSION = "v1";
    private static final String SEPARATOR = ".";
    private static final String HMAC_ALGORITHM = "HmacSHA256";
    private static final int FIELD_COUNT = 7;
    private static final int VERSION_FIELD = 0;
    private static final int WORKER_FIELD = 1;
    private static final int SITE_FIELD = 2;
    private static final int ISSUED_FIELD = 3;
    private static final int EXPIRES_FIELD = 4;
    private static final int NONCE_FIELD = 5;
    private static final int SIGNATURE_FIELD = 6;
    private static final int HEX_BASE = 16;
    private static final int HIGH_NIBBLE_SHIFT = 4;
    private static final int NIBBLE_MASK = 0xF;

    /**
     * Сериализует пропуск и подписывает ключом выдачи.
     *
     * @param secret ключ выдачи
     * @return строка для QR
     */
    public String encode(byte[] secret) {
        String body = String.join(SEPARATOR, VERSION, workerId.toString(), siteId.toString(),
                Long.toString(issuedAt.getEpochSecond()), Long.toString(expiresAt.getEpochSecond()), nonce.toString());
        return body + SEPARATOR + sign(body, secret);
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
        if (parts.length != FIELD_COUNT || !VERSION.equals(parts[VERSION_FIELD]) || !signatureValid(parts, secret)) {
            return null;
        }
        return parse(parts);
    }

    private static boolean signatureValid(String[] parts, byte[] secret) {
        String body = String.join(SEPARATOR, parts[VERSION_FIELD], parts[WORKER_FIELD], parts[SITE_FIELD],
                parts[ISSUED_FIELD], parts[EXPIRES_FIELD], parts[NONCE_FIELD]);
        String expected = sign(body, secret);
        return MessageDigest.isEqual(expected.getBytes(StandardCharsets.UTF_8),
                parts[SIGNATURE_FIELD].getBytes(StandardCharsets.UTF_8));
    }

    private static PassPayload parse(String[] parts) {
        try {
            return new PassPayload(UUID.fromString(parts[WORKER_FIELD]), UUID.fromString(parts[SITE_FIELD]),
                    Instant.ofEpochSecond(Long.parseLong(parts[ISSUED_FIELD])),
                    Instant.ofEpochSecond(Long.parseLong(parts[EXPIRES_FIELD])),
                    UUID.fromString(parts[NONCE_FIELD]));
        } catch (IllegalArgumentException bad) {
            return null;
        }
    }

    private static String sign(String body, byte[] secret) {
        try {
            Mac mac = Mac.getInstance(HMAC_ALGORITHM);
            mac.init(new SecretKeySpec(secret, HMAC_ALGORITHM));
            byte[] raw = mac.doFinal(body.getBytes(StandardCharsets.UTF_8));
            StringBuilder hex = new StringBuilder(raw.length * 2);
            for (byte digit : raw) {
                hex.append(Character.forDigit((digit >> HIGH_NIBBLE_SHIFT) & NIBBLE_MASK, HEX_BASE))
                        .append(Character.forDigit(digit & NIBBLE_MASK, HEX_BASE));
            }
            return hex.toString();
        } catch (Exception broken) {
            throw new IllegalStateException("HMAC недоступен", broken);
        }
    }
}
