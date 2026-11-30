// Чтение QR с камеры киоска (операция 4.4.1).
// Камера открывается через getUserMedia, кадры разбираются детектором BarcodeDetector,
// при его отсутствии — ручной ввод для тестового стенда.

export function pickCamera(devices) {
  const video = devices.filter((d) => d.kind === "videoinput");
  return video.find((d) => /front|user/i.test(d.label)) ?? video[0] ?? null;
}

export function decodeSupport(win) {
  return typeof win !== "undefined" && "BarcodeDetector" in win ? "native" : "manual";
}

export function normalizeQr(raw) {
  const value = (raw ?? "").trim();
  if (!value) return null;
  return value.startsWith("v1.") ? value : null;
}

export async function scanLoop(video, onCode, { intervalMs = 400, detector } = {}) {
  const det = detector ?? new BarcodeDetector({ formats: ["qr_code"] });
  let stopped = false;
  async function tick() {
    if (stopped) return;
    try {
      const codes = await det.detect(video);
      const hit = codes.map((c) => normalizeQr(c.rawValue)).find(Boolean);
      if (hit) {
        onCode(hit);
        return;
      }
    } catch {
      // кадр ещё не готов — пробуем следующий
    }
    setTimeout(tick, intervalMs);
  }
  tick();
  return () => { stopped = true; };
}
