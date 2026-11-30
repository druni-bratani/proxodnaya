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
  const overnight = new Date(shift.ends) < new Date(shift.starts) || new Date(shift.ends).getDate() !== new Date(shift.starts).getDate();
  return `${fmt(shift.starts)}–${fmt(shift.ends)}${overnight ? " (ночная)" : ""}`;
}

export function weekSummary(days) {
  const total = days.reduce((acc, d) => acc + d.minutes, 0);
  const incomplete = days.filter((d) => d.incomplete).length;
  return { totalText: formatDuration(total), incomplete, days: days.length };
}
