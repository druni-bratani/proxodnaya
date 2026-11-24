--liquibase formatted sql

--changeset people:20261123210000-site-access
create table worker_site_access_changes (
    id bigint generated always as identity primary key,
    worker_id uuid not null references workers (id),
    site_id uuid not null,
    starts_at timestamptz not null,
    ends_at timestamptz not null,
    revoked boolean not null,
    changed_at timestamptz not null,
    changed_by text not null,
    check (ends_at > starts_at)
);

create index worker_site_access_current
    on worker_site_access_changes (worker_id, site_id, id desc);
--rollback drop table worker_site_access_changes;
