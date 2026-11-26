--liquibase formatted sql

--changeset people:20261126100000-pass-presentations
create table pass_presentations (
    nonce uuid primary key,
    worker_id uuid not null references workers (id),
    site_id uuid not null,
    presented_at timestamptz not null
);

create index pass_presentations_worker
    on pass_presentations (worker_id, presented_at desc);
--rollback drop table pass_presentations;
