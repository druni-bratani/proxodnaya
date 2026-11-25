import { permitStatus, validatePermit, validateWorker } from "./rules.mjs";

const worker = document.querySelector("#worker");
const permit = document.querySelector("#permit");
const workerResult = document.querySelector("#worker-result");
const permitResult = document.querySelector("#permit-result");
const blockButton = document.querySelector("#block");
const revokeButton = document.querySelector("#revoke");
let savedWorker;
let savedPermit;

function report(element, message, error = false) {
  element.textContent = message;
  element.classList.toggle("error", error);
}

function formValues(form, result, validate) {
  const values = Object.fromEntries(new FormData(form));
  form.querySelectorAll("[aria-invalid]").forEach((field) => field.removeAttribute("aria-invalid"));
  const error = validate(values);
  if (!error) return values;
  const field = form.elements.namedItem(error.name);
  field.setAttribute("aria-invalid", "true");
  report(result, error.message, true);
  field.focus();
  return null;
}

function renderWorker() {
  report(workerResult, savedWorker.blocked ? "Статус: заблокирован." : "Статус: активен.");
  blockButton.hidden = false;
  blockButton.textContent = savedWorker.blocked ? "Разблокировать" : "Заблокировать";
  permit.querySelector("fieldset").disabled = false;
  document.querySelector("#permit-hint").textContent = "Время вводится в часовом поясе устройства.";
}

function renderPermit() {
  const blocked = savedWorker.blocked ? " Карточка заблокирована." : "";
  report(permitResult, `${savedPermit.site}: ${permitStatus(savedPermit)}.${blocked}`);
  revokeButton.hidden = savedPermit.revoked;
}

worker.addEventListener("submit", (event) => {
  event.preventDefault();
  const values = formValues(worker, workerResult, validateWorker);
  if (!values) return;
  savedWorker = { ...values, blocked: savedWorker?.blocked ?? false };
  renderWorker();
});

blockButton.addEventListener("click", () => {
  savedWorker.blocked = !savedWorker.blocked;
  renderWorker();
  if (savedPermit) renderPermit();
});

permit.addEventListener("submit", (event) => {
  event.preventDefault();
  if (!savedWorker) return;
  const values = formValues(permit, permitResult, validatePermit);
  if (!values) return;
  savedPermit = { ...values, revoked: false };
  renderPermit();
});

revokeButton.addEventListener("click", () => {
  savedPermit.revoked = true;
  renderPermit();
});
