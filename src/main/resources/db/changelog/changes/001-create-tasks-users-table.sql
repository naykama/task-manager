create table if not exists tasks (
    id serial primary key,
    title varchar(100) not null,
    description text,
    status varchar(50) not null default 'new' check (status in ('new', 'in_progress', 'done', 'cancelled')),
    created_at timestamp not null,
    updated_at timestamp not null
);

create table if not exists users (
    id serial primary key,
    name varchar(100) not null,
    email varchar(100) not null
);
