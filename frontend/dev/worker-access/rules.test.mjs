import assert from "node:assert/strict";
import test from "node:test";
import { permitStatus, validatePermit, validateWorker } from "./rules.mjs";

test("обязательные поля и ограничение длины", () => {
  const worker = { fullName: "Тестовый Рабочий", position: "Монтажник", contractor: "Тест" };
  assert.equal(validateWorker(worker), null);
  assert.equal(validateWorker({ ...worker, fullName: "   " }).name, "fullName");
  assert.equal(validateWorker({ ...worker, position: "а".repeat(200) }), null);
  assert.equal(validateWorker({ ...worker, position: "а".repeat(201) }).name, "position");
});

const permit = { site: "Учебная площадка", starts: "2026-11-25T10:00", ends: "2026-11-25T11:00" };
test("валидация площадки и периода", () => {
  assert.equal(validatePermit(permit), null);
  assert.equal(validatePermit({ ...permit, site: "" }).name, "site");
  assert.equal(validatePermit({ ...permit, starts: "" }).name, "starts");
  assert.equal(validatePermit({ ...permit, ends: permit.starts }).name, "ends");
});

test("границы действия допуска и отзыв", () => {
  const start = Date.parse(permit.starts);
  const end = Date.parse(permit.ends);
  assert.equal(permitStatus(permit, start - 1), "Ещё не начался");
  assert.equal(permitStatus(permit, start), "Действует");
  assert.equal(permitStatus(permit, end), "Истёк");
  assert.equal(permitStatus({ ...permit, revoked: true }, start), "Отозван");
});
