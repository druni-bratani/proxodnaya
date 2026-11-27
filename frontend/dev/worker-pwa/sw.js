// Service worker приложения рабочего: кэширует оболочку и последний пропуск,
// чтобы QR показывался без сети телефона (операция 4.2.2).
const CACHE = "proxodnaya-worker-v1";
const SHELL = ["./", "./index.html", "./pass-cache.mjs"];

self.addEventListener("install", (event) => {
  event.waitUntil(caches.open(CACHE).then((cache) => cache.addAll(SHELL)));
  self.skipWaiting();
});

self.addEventListener("activate", (event) => {
  event.waitUntil(clients.claim());
});

self.addEventListener("fetch", (event) => {
  if (event.request.method !== "GET") return;
  event.respondWith(
    caches.match(event.request).then((hit) => hit || fetch(event.request).catch(() => caches.match("./index.html")))
  );
});
