// Пометка ночной смены: конец позже начала по времени суток либо в другие сутки (BUG-03).
export function isOvernight(shift) {
  const starts = new Date(shift.starts);
  const ends = new Date(shift.ends);
  return ends < starts || ends.getDate() !== starts.getDate() || ends.getHours() < starts.getHours();
}

// Экран смен и рабочего времени (операция 4.5.4).
// Список назначенных смен и итог отработанного времени за период.

export function formatDuration(minutes) {
  const h = Math.floor(minutes / 60);
  const m = minutes % 60;
  if (h === 0) return `${m} мин`;
  return m === 0 ? `${h} ч` : `${h} ч ${String(m).padStart(2, "0")} мин`;
}

export function shiftLabel(shift) {
  const fmt = (iso) => new Date(iso).toLocaleTimeString("ru-RU", { hour: "2-digit", minute: "2-digit" });
  return `${fmt(shift.starts)}–${fmt(shift.ends)}${isOvernight(shift) ? " (ночная)" : ""}`;
}

export function weekSummary(days) {
  const total = days.reduce((acc, d) => acc + d.minutes, 0);
  const incomplete = days.filter((d) => d.incomplete).length;
  return { totalText: formatDuration(total), incomplete, days: days.length };
}
