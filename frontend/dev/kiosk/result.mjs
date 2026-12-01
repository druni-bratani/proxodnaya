// Экран результата прохода (операция 4.4.3).
// Показывает решение сервера крупно: разрешён/отказ, причину и ФИО рабочего.

export const REASONS = {
  ALLOWED: "Проход разрешён",
  PASS_MALFORMED: "Пропуск не читается",
  PASS_BAD_SIGNATURE: "Пропуск подделан или повреждён",
  PASS_NOT_STARTED: "Пропуск ещё не действует",
  PASS_EXPIRED: "Срок пропуска истёк",
  PASS_REPLAYED: "Пропуск уже предъявлялся",
  WRONG_SITE: "Пропуск выдан для другой площадки",
  WORKER_NOT_FOUND: "Рабочий не найден",
  WORKER_BLOCKED: "Рабочий заблокирован",
  ACCESS_MISSING: "Допуск не выдан",
  ACCESS_REVOKED: "Допуск отозван",
  ACCESS_NOT_STARTED: "Допуск ещё не начался",
  ACCESS_EXPIRED: "Срок допуска истёк",
  FACE_MISMATCH: "Лицо не совпало с эталоном",
};

export function resultView({ allowed, reason, workerName }) {
  const text = REASONS[reason] ?? "В проходе отказано";
  if (allowed) {
    return { tone: "allow", title: "Проходите", detail: workerName ?? "" };
  }
  return { tone: "deny", title: "Проход закрыт", detail: text };
}

export function holdMs({ allowed }) {
  return allowed ? 2500 : 4000;
}
