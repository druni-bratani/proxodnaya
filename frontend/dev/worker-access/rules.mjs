export function validateWorker(fields) {
  for (const [name, label] of [["fullName", "ФИО"], ["position", "должность"], ["contractor", "подрядчика"]]) {
    const value = fields[name];
    if (!value.trim()) return { name, message: `Укажите ${label}.` };
    if (value.length > 200) return { name, message: "Введите не больше 200 символов." };
  }
  return null;
}

export function validatePermit({ site, starts, ends }) {
  if (!site.trim()) return { name: "site", message: "Укажите площадку." };
  const startTime = new Date(starts).getTime();
  const endTime = new Date(ends).getTime();
  if (!Number.isFinite(startTime)) return { name: "starts", message: "Укажите начало допуска." };
  if (!Number.isFinite(endTime) || endTime <= startTime) {
    return { name: "ends", message: "Окончание должно быть позже начала допуска." };
  }
  return null;
}

export function permitStatus({ starts, ends, revoked }, now = Date.now()) {
  if (revoked) return "Отозван";
  if (now < new Date(starts).getTime()) return "Ещё не начался";
  if (now >= new Date(ends).getTime()) return "Истёк";
  return "Действует";
}
