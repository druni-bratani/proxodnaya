import test from "node:test";
import assert from "node:assert/strict";
import { apiBaseUrl } from "./api-client.mjs";

test("базовый адрес API по умолчанию — origin страницы", () => {
  assert.equal(apiBaseUrl({ origin: "https://stand.example", search: "" }), "https://stand.example");
});

test("базовый адрес API можно переопределить параметром ?api=", () => {
  assert.equal(apiBaseUrl({ origin: "https://stand.example", search: "?api=http://localhost:8081" }), "http://localhost:8081");
});
