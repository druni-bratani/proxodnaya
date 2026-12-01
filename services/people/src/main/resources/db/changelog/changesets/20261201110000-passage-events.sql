--liquibase formatted sql

--changeset people:20261201110000-passage-events
create table passage_events (
    id bigint generated always as identity primary key,
    worker_id uuid references workers (id),
    site_id uuid not null,
    kind text not null check (kind in ('ENTRY', 'EXIT', 'DENIED')),
    reason text not null,
    happened_at timestamptz not null
);

create index passage_events_worker_time
    on passage_events (worker_id, happened_at desc);

create index passage_events_site_time
    on passage_events (site_id, happened_at desc);
--rollback drop table passage_events;
