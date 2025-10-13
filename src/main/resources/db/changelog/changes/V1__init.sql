create type currency as enum ('RUB', 'USD', 'EUR');
create type card_status as enum ('ACTIVE', 'INACTIVE', 'BLOCKED');
create type card_type as enum ('MIR', 'VISA', 'MASTERCARD');
create type roles as enum ('ADMIN', 'USER');

create table account
(
    id         uuid                        not null,
    balance    decimal                     not null,
    currency   currency,
    created_at timestamp without time zone not null default now(),
    updated_at timestamp without time zone,
    user_id    uuid,
    constraint pk_account primary key (id)
);

create table card
(
    id                  uuid                        not null,
    user_id             uuid                        not null,
    encrypt_card_number varchar(255)                not null,
    encrypt_cvv         varchar(255)                not null,
    expiry_month        integer                     not null,
    expiry_year         integer                     not null,
    card_type           card_type,
    card_status         card_status,
    cardholder_name     varchar(255),
    created_at          timestamp without time zone not null default now(),
    updated_at          timestamp without time zone,
    account_id          uuid,
    constraint pk_card primary key (id)
);

create table users
(
    id          uuid                        not null,
    first_name  varchar(255)                not null,
    last_name   varchar(255)                not null,
    middle_name varchar(255),
    roles       roles,
    email       varchar(255)                not null,
    password    varchar(255)                not null,
    created_at  timestamp without time zone not null default now(),
    updated_at  timestamp without time zone,
    constraint pk_users primary key (id)
);

alter table account
    add constraint fk_account_on_user foreign key (user_id) references users (id);

alter table card
    add constraint fk_card_on_account foreign key (account_id) references account (id);


