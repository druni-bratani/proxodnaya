import assert from "node:assert/strict";
import test from "node:test";
import { passStatus, statusColor } from "./rules.mjs";

const permit = { starts: "2026-11-25T08:00", ends: "2026-11-25T20:00", revoked: false };
const shift = { starts: "2026-11-25T09:00", ends: "2026-11-25T18:00" };
const at = (h, m = 0) => new Date(`2026-11-25T${String(h).padStart(2, "0")}:${String(m).padStart(2, "0")}:00`).getTime();

test("нет допуска и отозванный допуск", () => {
  assert.equal(passStatus({ permit: null }, at(10)).level, "deny");
  assert.equal(passStatus({ permit: { ...permit, revoked: true }, shift }, at(10)).level, "deny");
});

test("границы срока допуска", () => {
  assert.equal(passStatus({ permit, shift }, at(7)).level, "wait");
  assert.equal(passStatus({ permit, shift }, at(20)).level, "deny");
});

test("статусы внутри смены", () => {
  assert.equal(passStatus({ permit, shift }, at(10)).level, "ok");
  assert.equal(passStatus({ permit, shift }, at(8, 30)).level, "warn");
  assert.equal(passStatus({ permit, shift }, at(19)).level, "warn");
});

test("допуск без смены", () => {
  assert.equal(passStatus({ permit, shift: null }, at(10)).level, "warn");
});

test("цвета статусов определены", () => {
  for (const level of ["ok", "warn", "wait", "deny"]) assert.ok(statusColor(level).startsWith("#"));
});
