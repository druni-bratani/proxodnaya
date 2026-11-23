"""Сводка ошибок сверки по оценкам из CSV без кадров и эмбеддингов."""

import argparse
import csv
import json
import math
from collections.abc import Iterable
from pathlib import Path

REQUIRED_FIELDS = {"expected", "score"}


def summarize(reader: Iterable[dict[str, str]], threshold: float) -> dict[str, int | float | None]:
    if not math.isfinite(threshold) or not -1 <= threshold <= 1:
        raise ValueError("Порог должен быть числом от -1 до 1.")

    genuine = impostor = false_accept = false_reject = unscored = 0
    for line, row in enumerate(reader, start=2):
        expected = row.get("expected")
        if expected not in {"genuine", "impostor"}:
            raise ValueError(f"Строка {line}: expected должен быть genuine или impostor.")
        raw_score = row.get("score") or ""
        if not raw_score.strip():
            unscored += 1
            continue
        try:
            score = float(raw_score)
        except ValueError as error:
            raise ValueError(f"Строка {line}: некорректная оценка сходства.") from error
        if not math.isfinite(score) or not -1 <= score <= 1:
            raise ValueError(f"Строка {line}: оценка сходства должна быть от -1 до 1.")
        if expected == "genuine":
            genuine += 1
            false_reject += int(score < threshold)
        else:
            impostor += 1
            false_accept += int(score >= threshold)

    return {
        "threshold": threshold,
        "genuine": genuine,
        "impostor": impostor,
        "false_reject": false_reject,
        "false_accept": false_accept,
        "unscored": unscored,
        "frr": false_reject / genuine if genuine else None,
        "far": false_accept / impostor if impostor else None,
    }


def main() -> None:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("csv_path", type=Path, help="CSV с колонками expected,score")
    parser.add_argument("--threshold", type=float, required=True, help="Порог оценки сходства")
    args = parser.parse_args()
    try:
        with args.csv_path.open(encoding="utf-8-sig", newline="") as stream:
            reader = csv.DictReader(stream)
            if not REQUIRED_FIELDS.issubset(reader.fieldnames or ()):
                raise ValueError("В CSV нужны колонки expected и score.")
            summary = summarize(reader, args.threshold)
    except (OSError, ValueError) as error:
        parser.error(str(error))
    print(json.dumps(summary, ensure_ascii=False, indent=2))


if __name__ == "__main__":
    main()
