// Клиент API журнала и присутствия для панели администратора (операция 4.6.3).
// Панель запрашивает ручки из 4.6.1; при недоступности API показывает демонстрационные
// данные стенда с пометкой — так экран не «молчит» при обрыве связи.

export async function fetchPresence(baseUrl, siteId) {
  const res = await fetch(`${baseUrl}/api/v1/sites/${siteId}/presence`);
  if (!res.ok) throw new Error(`presence: ${res.status}`);
  return res.json();
}

export async function fetchEvents(baseUrl, siteId, { workerId = "", kind = "", from = "", until = "" } = {}) {
  const params = new URLSearchParams();
  if (workerId) params.set("workerId", workerId);
  if (kind) params.set("kind", kind);
  if (from) params.set("from", from);
  if (until) params.set("until", until);
  const res = await fetch(`${baseUrl}/api/v1/sites/${siteId}/events?${params}`);
  if (!res.ok) throw new Error(`events: ${res.status}`);
  return res.json();
}

export function apiBaseUrl(location) {
  const params = new URLSearchParams(location.search);
  return params.get("api") ?? location.origin;
}
