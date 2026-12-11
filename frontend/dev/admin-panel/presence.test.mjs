import test from "node:test";
import assert from "node:assert/strict";
import { eventRow, applyFilters, presenceSummary, kindLabel } from "./presence.mjs";

test("метки и цвета типов событий", () => {
  assert.equal(kindLabel("ENTRY"), "Вход");
  assert.equal(kindLabel("DENIED"), "Отказ");
  assert.equal(kindLabel("UNKNOWN"), "UNKNOWN");
});

test("строка журнала форматирует время и причину", () => {
  const row = eventRow({ workerId: "w1", kind: "DENIED", reason: "EXPIRED", happenedAt: "2026-12-04T08:14:47Z" });
  assert.equal(row.label, "Отказ");
  assert.equal(row.reason, "EXPIRED");
  assert.match(row.time, /04\.12/);
});

test("фильтр по типу события", () => {
  const rows = [
    eventRow({ workerId: "w1", kind: "ENTRY", reason: "", happenedAt: "2026-12-04T08:00:00Z" }),
    eventRow({ workerId: "w2", kind: "DENIED", reason: "EXPIRED", happenedAt: "2026-12-04T09:00:00Z" }),
  ];
  assert.equal(applyFilters(rows, { kind: "DENIED" }).length, 1);
  assert.equal(applyFilters(rows, { workerId: "w1" }).length, 1);
  assert.equal(applyFilters(rows, {}).length, 2);
});

test("сводка присутствия склоняется", () => {
  assert.equal(presenceSummary([]), "На площадке никого нет");
  assert.equal(presenceSummary(["a"]), "На площадке 1 человек");
  assert.equal(presenceSummary(["a", "b", "c"]), "На площадке 3 человека");
  assert.equal(presenceSummary(["a", "b", "c", "d", "e", "f"]), "На площадке 6 человек");
});
