create table if not exists outbox_events (
    id             bigserial primary key,
    aggregate_type varchar(50) not null,
    aggregate_id   varchar(100) not null,
    event_type     varchar(100) not null,
    payload        text        not null,
    status         varchar(20) not null default 'PENDING'
        check (status in ('PENDING', 'SENT')),
    created_at     timestamp   not null
);