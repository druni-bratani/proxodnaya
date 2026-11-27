import assert from "node:assert/strict";
import test from "node:test";
import { cachePass, loadPass, offlineState } from "./pass-cache.mjs";

function memoryStorage() {
  const map = new Map();
  return { getItem: (k) => map.get(k) ?? null, setItem: (k, v) => map.set(k, v) };
}

const pass = { qr: "v1.a.b.1.2.c.sig", expiresAt: "2026-11-27T20:00:00Z", workerName: "Тестовый Рабочий" };

test("пропуск кэшируется и читается", () => {
  const storage = memoryStorage();
  cachePass(storage, pass, 1000);
  assert.equal(loadPass(storage).qr, pass.qr);
});

test("пустое и битое хранилище", () => {
  const storage = memoryStorage();
  assert.equal(loadPass(storage), null);
  storage.setItem("proxodnaya.pass.v1", "{битое");
  assert.equal(loadPass(storage), null);
});

test("офлайн-доступность и возраст кэша", () => {
  const storage = memoryStorage();
  cachePass(storage, pass, 0);
  const record = loadPass(storage);
  assert.equal(offlineState(record, 60000).available, true);
  assert.equal(offlineState(record, 60000).ageText, "1 мин назад");
  assert.equal(offlineState(null, 60000).available, false);
});

test("истёкший пропуск недоступен офлайн", () => {
  const storage = memoryStorage();
  cachePass(storage, pass, 0);
  const record = loadPass(storage);
  const after = new Date("2026-11-28T00:00:00Z").getTime();
  assert.equal(offlineState(record, after).available, false);
});
