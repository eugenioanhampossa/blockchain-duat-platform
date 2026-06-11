create table app_user
(
    id            uuid primary key,
    username      varchar(120)             not null,
    email         varchar(180)             not null,
    full_name     varchar(180)             not null,
    password_hash varchar(255)             not null,
    role          varchar(30)              not null,
    active        boolean                  not null,
    created_at    timestamp with time zone not null,
    updated_at    timestamp with time zone not null,
    constraint uk_app_user_username unique (username),
    constraint uk_app_user_email unique (email)
);

create table refresh_token
(
    id         uuid primary key,
    user_id    uuid                     not null,
    token_id   varchar(120)             not null,
    expires_at timestamp with time zone not null,
    revoked_at timestamp with time zone,
    created_at timestamp with time zone not null,
    constraint uk_refresh_token_token_id unique (token_id),
    constraint fk_refresh_token_user foreign key (user_id) references app_user (id)
);

create table duat
(
    id             uuid primary key,
    numero_duat    bigint                   not null,
    nome_titular   varchar(255)             not null,
    provincia      varchar(120)             not null,
    distrito       varchar(120)             not null,
    bairro         varchar(120)             not null,
    quarteirao     varchar(120),
    numero_terreno varchar(120)             not null,
    area           numeric(19, 2)           not null,
    coordenadas    varchar(500)             not null,
    status         varchar(40)              not null,
    submitted_by   uuid                     not null,
    created_at     timestamp with time zone not null,
    updated_at     timestamp with time zone not null,
    version        bigint                   not null,
    constraint uk_duat_numero_duat unique (numero_duat),
    constraint fk_duat_submitted_by_user foreign key (submitted_by) references app_user (id)
);

create table audit_entry
(
    id             uuid primary key,
    duat_id        uuid                     not null,
    actor_id       uuid                     not null,
    action         varchar(60)              not null,
    previous_state varchar(40),
    new_state      varchar(40),
    details        text,
    timestamp      timestamp with time zone not null,
    constraint fk_audit_entry_duat foreign key (duat_id) references duat (id),
    constraint fk_audit_entry_actor_user foreign key (actor_id) references app_user (id)
);

create table document_metadata
(
    id                uuid primary key,
    duat_id           uuid                     not null,
    uploaded_by       uuid                     not null,
    document_type     varchar(60)              not null,
    original_filename varchar(255)             not null,
    stored_filename   varchar(255)             not null,
    content_type      varchar(150)             not null,
    size              bigint                   not null,
    storage_path      varchar(500)             not null,
    created_at        timestamp with time zone not null,
    constraint uk_document_metadata_stored_filename unique (stored_filename),
    constraint fk_document_metadata_duat foreign key (duat_id) references duat (id),
    constraint fk_document_metadata_uploaded_by_user foreign key (uploaded_by) references app_user (id)
);

create table duat_sequence
(
    name       varchar(50) primary key,
    last_value bigint not null,
    version    bigint not null
);

insert into duat_sequence(name, last_value, version)
values ('DEFAULT', 0, 0);

create index idx_duat_status on duat (status);
create index idx_duat_location on duat (provincia, distrito, bairro, numero_terreno);
create index idx_audit_duat_timestamp on audit_entry (duat_id, timestamp desc);
create index idx_document_duat on document_metadata (duat_id);
create index idx_refresh_token_user on refresh_token (user_id);

