import assert from "node:assert/strict";
import test from "node:test";
import { normalizeQr, pickCamera, decodeSupport } from "./scan.mjs";

test("выбор фронтальной камеры", () => {
  const devices = [
    { kind: "audioinput", label: "mic" },
    { kind: "videoinput", label: "USB Camera" },
    { kind: "videoinput", label: "Front facing" },
  ];
  assert.equal(pickCamera(devices).label, "Front facing");
  assert.equal(pickCamera([devices[0]]), null);
});

test("поддержка декодера", () => {
  assert.equal(decodeSupport({}), "manual");
  assert.equal(decodeSupport({ BarcodeDetector: class {} }), "native");
});

test("нормализация содержимого QR", () => {
  assert.equal(normalizeQr("  v1.a.b.1.2.c.sig  "), "v1.a.b.1.2.c.sig");
  assert.equal(normalizeQr("https://example.com"), null);
  assert.equal(normalizeQr(""), null);
  assert.equal(normalizeQr(null), null);
});
