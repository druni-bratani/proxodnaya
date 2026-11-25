// Блок статуса допуска и смены рабочего (операция 4.2.3).
// Показывает рабочему, действует ли его допуск и какая смена назначена.

export function passStatus({ permit, shift }, now = Date.now()) {
  if (!permit) return { level: "deny", text: "Допуск не выдан" };
  if (permit.revoked) return { level: "deny", text: "Допуск отозван" };
  const start = new Date(permit.starts).getTime();
  const end = new Date(permit.ends).getTime();
  if (now < start) return { level: "wait", text: `Допуск начнётся ${formatDate(start)}` };
  if (now >= end) return { level: "deny", text: "Срок допуска истёк" };
  if (!shift) return { level: "warn", text: "Допуск действует, смена не назначена" };
  const shiftStart = new Date(shift.starts).getTime();
  const shiftEnd = new Date(shift.ends).getTime();
  if (now >= shiftStart && now < shiftEnd) {
    return { level: "ok", text: `Смена идёт до ${formatTime(shiftEnd)}` };
  }
  if (now < shiftStart) return { level: "warn", text: `Смена начнётся ${formatTime(shiftStart)}` };
  return { level: "warn", text: "Смена завершена" };
}

export function statusColor(level) {
  return { ok: "#1a7f37", warn: "#9a6700", wait: "#57606a", deny: "#cf222e" }[level] ?? "#57606a";
}

function formatDate(ts) {
  return new Date(ts).toLocaleString("ru-RU", { day: "numeric", month: "long", hour: "2-digit", minute: "2-digit" });
}
function formatTime(ts) {
  return new Date(ts).toLocaleTimeString("ru-RU", { hour: "2-digit", minute: "2-digit" });
}
