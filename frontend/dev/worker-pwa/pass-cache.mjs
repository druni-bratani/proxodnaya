// Офлайн-показ выданного пропуска (операция 4.2.2).
// Пропуск кэшируется в момент выдачи и показывается без сети вместе
// с отметкой о времени последней синхронизации.

const STORE_KEY = "proxodnaya.pass.v1";

export function cachePass(storage, pass, now = Date.now()) {
  const record = { qr: pass.qr, expiresAt: pass.expiresAt, workerName: pass.workerName, syncedAt: now };
  storage.setItem(STORE_KEY, JSON.stringify(record));
  return record;
}

export function loadPass(storage) {
  const raw = storage.getItem(STORE_KEY);
  if (!raw) return null;
  try {
    return JSON.parse(raw);
  } catch {
    return null;
  }
}

export function offlineState(record, now = Date.now()) {
  if (!record) return { available: false, reason: "Пропуск не выдан" };
  if (now >= new Date(record.expiresAt).getTime()) return { available: false, reason: "Срок пропуска истёк" };
  const minutes = Math.max(0, Math.round((now - record.syncedAt) / 60000));
  return { available: true, ageText: minutes === 0 ? "только что" : `${minutes} мин назад` };
}
