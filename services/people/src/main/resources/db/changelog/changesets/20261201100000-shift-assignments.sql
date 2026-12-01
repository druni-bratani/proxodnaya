--liquibase formatted sql

--changeset people:20261201100000-shift-assignments
create table shift_assignments (
    id bigint generated always as identity primary key,
    worker_id uuid not null references workers (id),
    shift_id uuid not null,
    starts_at timestamptz not null,
    ends_at timestamptz not null,
    assigned_at timestamptz not null,
    assigned_by text not null,
    check (ends_at > starts_at)
);

create index shift_assignments_worker
    on shift_assignments (worker_id, starts_at);
--rollback drop table shift_assignments;
