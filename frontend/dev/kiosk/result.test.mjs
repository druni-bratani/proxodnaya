import assert from "node:assert/strict";
import test from "node:test";
import { resultView, holdMs, REASONS } from "./result.mjs";

test("разрешённый проход", () => {
  const view = resultView({ allowed: true, reason: "ALLOWED", workerName: "Тестовый Рабочий" });
  assert.equal(view.tone, "allow");
  assert.equal(view.detail, "Тестовый Рабочий");
});

test("отказ с известной причиной", () => {
  const view = resultView({ allowed: false, reason: "PASS_REPLAYED" });
  assert.equal(view.tone, "deny");
  assert.equal(view.detail, "Пропуск уже предъявлялся");
});

test("неизвестная причина не роняет экран", () => {
  const view = resultView({ allowed: false, reason: "WHAT" });
  assert.equal(view.detail, "В проходе отказано");
});

test("все серверные причины имеют текст", () => {
  for (const key of ["PASS_MALFORMED", "PASS_EXPIRED", "PASS_REPLAYED", "WRONG_SITE", "FACE_MISMATCH", "ACCESS_REVOKED"]) {
    assert.ok(REASONS[key], key);
  }
});

test("отказ держится дольше разрешения", () => {
  assert.ok(holdMs({ allowed: false }) > holdMs({ allowed: true }));
});

test("серия отказов сокращает удержание экрана до полутора секунд", async () => {
  const { holdMs } = await import("./result.mjs");
  assert.equal(holdMs({ allowed: false }, 0), 4000);
  assert.equal(holdMs({ allowed: false }, 2), 2000);
  assert.equal(holdMs({ allowed: false }, 5), 1500);
  assert.equal(holdMs({ allowed: true }, 5), 2500);
});
