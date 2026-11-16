"""Проверка регистрации через HTTP с реальными моделями и PostgreSQL."""

from collections.abc import Callable
from uuid import uuid4

import pytest
from fastapi.testclient import TestClient
from psycopg_pool import ConnectionPool

from face.core.config import Settings
from face.core.security import TokenVerifier
from face.domain.model import Image
from face.domain.service import FaceService
from face.infra.crypto import TemplateCipher
from face.infra.images import encode
from face.infra.migrate import migrate
from face.infra.models import SFaceEmbedder, YuNetDetector
from face.infra.repository import PostgresTemplateStore
from face.main import create_app
from tests.conftest import KEY

pytestmark = [pytest.mark.db, pytest.mark.models]


def test_enroll_and_delete(
    database: str,
    detector: YuNetDetector,
    embedder: SFaceEmbedder,
    settings: Settings,
    verifier: TokenVerifier,
    token: Callable[..., str],
    lena: Image,
) -> None:
    migrate(database)
    worker_id = str(uuid4())
    frame = encode(lena)
    people = {"Authorization": f"Bearer {token(['SVC_PEOPLE'])}"}
    access = {"Authorization": f"Bearer {token(['SVC_ACCESS'])}"}
    enrollment = {"workerId": worker_id, "frames": [frame]}
    verification = {**enrollment, "challenge": "NOD"}

    with ConnectionPool(database, min_size=1, max_size=2, open=True) as pool:
        store = PostgresTemplateStore(pool, TemplateCipher(KEY))
        service = FaceService(detector, embedder, store, settings)
        with TestClient(create_app(service, verifier, settings)) as client:
            assert client.post("/internal/face/enroll", json=enrollment, headers=access).status_code == 403
            enrolled = client.post("/internal/face/enroll", json=enrollment, headers=people)
            assert enrolled.status_code == 200
            assert enrolled.json()["templates"] == 1
            assert len(store.load(worker_id)) == 1

            matched = client.post("/internal/face/verify", json=verification, headers=access)
            assert matched.status_code == 200
            assert matched.json()["match"] is True

            assert client.delete(f"/internal/face/workers/{worker_id}", headers=people).status_code == 204
            missing = client.post("/internal/face/verify", json=verification, headers=access)
            assert missing.status_code == 200
            assert missing.json()["reason"] == "FACE_NOT_ENROLLED"
