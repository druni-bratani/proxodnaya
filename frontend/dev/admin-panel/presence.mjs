// Панель присутствия и журнала администратора (операции 4.6.2, 4.6.3).
// Строки журнала группируются по рабочему, фильтры повторяют параметры API.

export function kindLabel(kind) {
  return { ENTRY: "Вход", EXIT: "Выход", DENIED: "Отказ" }[kind] ?? kind;
}

export function kindColor(kind) {
  return { ENTRY: "#3fb950", EXIT: "#58a6ff", DENIED: "#f85149" }[kind] ?? "#8b949e";
}

export function formatTime(iso) {
  const d = new Date(iso);
  const pad = (n) => String(n).padStart(2, "0");
  return `${pad(d.getDate())}.${pad(d.getMonth() + 1)} ${pad(d.getHours())}:${pad(d.getMinutes())}`;
}

export function eventRow(event) {
  return {
    time: formatTime(event.happenedAt),
    label: kindLabel(event.kind),
    color: kindColor(event.kind),
    reason: event.reason ?? "",
    workerId: event.workerId,
  };
}

export function applyFilters(rows, { workerId = "", kind = "" } = {}) {
  return rows.filter((row) => {
    if (workerId && row.workerId !== workerId) return false;
    if (kind && row.label !== kindLabel(kind)) return false;
    return true;
  });
}

export function presenceSummary(workers) {
  if (workers.length === 0) return "На площадке никого нет";
  if (workers.length === 1) return "На площадке 1 человек";
  if (workers.length < 5) return `На площадке ${workers.length} человека`;
  return `На площадке ${workers.length} человек`;
}
