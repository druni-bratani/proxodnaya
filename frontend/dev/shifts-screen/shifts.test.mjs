import assert from "node:assert/strict";
import test from "node:test";
import { formatDuration, shiftLabel, weekSummary } from "./shifts.mjs";

test("форматирование длительности", () => {
  assert.equal(formatDuration(0), "0 мин");
  assert.equal(formatDuration(45), "45 мин");
  assert.equal(formatDuration(120), "2 ч");
  assert.equal(formatDuration(685), "11 ч 25 мин");
});

test("подпись ночной смены", () => {
  const night = shiftLabel({ starts: "2026-12-01T20:00:00", ends: "2026-12-02T08:00:00" });
  assert.ok(night.includes("ночная"));
  const day = shiftLabel({ starts: "2026-12-01T08:00:00", ends: "2026-12-01T20:00:00" });
  assert.ok(!day.includes("ночная"));
});

test("сводка недели", () => {
  const summary = weekSummary([
    { minutes: 720, incomplete: false },
    { minutes: 685, incomplete: false },
    { minutes: 0, incomplete: true },
  ]);
  assert.equal(summary.totalText, "23 ч 25 мин");
  assert.equal(summary.incomplete, 1);
});
