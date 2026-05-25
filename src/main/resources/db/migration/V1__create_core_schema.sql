create table app_user (
    id uuid primary key,
    username varchar(120) not null unique,
    email varchar(180) not null unique,
    full_name varchar(180) not null,
    password_hash varchar(255) not null,
    role varchar(30) not null,
    active boolean not null,
    created_at timestamp with time zone not null,
    updated_at timestamp with time zone not null
);

create table refresh_token (
    id uuid primary key,
    user_id uuid not null references app_user(id),
    token_id varchar(120) not null unique,
    expires_at timestamp with time zone not null,
    revoked_at timestamp with time zone,
    created_at timestamp with time zone not null
);

create table duat (
    id uuid primary key,
    numero_duat bigint not null unique,
    nome_titular varchar(255) not null,
    provincia varchar(120) not null,
    distrito varchar(120) not null,
    bairro varchar(120) not null,
    quarteirao varchar(120),
    numero_terreno varchar(120) not null,
    area numeric(19, 2) not null,
    coordenadas varchar(500) not null,
    status varchar(40) not null,
    submitted_by uuid not null references app_user(id),
    created_at timestamp with time zone not null,
    updated_at timestamp with time zone not null,
    version bigint not null
);

create table audit_entry (
    id uuid primary key,
    duat_id uuid not null references duat(id),
    actor_id uuid not null references app_user(id),
    action varchar(60) not null,
    previous_state varchar(40),
    new_state varchar(40),
    details text,
    timestamp timestamp with time zone not null
);

create table document_metadata (
    id uuid primary key,
    duat_id uuid not null references duat(id),
    uploaded_by uuid not null references app_user(id),
    document_type varchar(60) not null,
    original_filename varchar(255) not null,
    stored_filename varchar(255) not null,
    content_type varchar(150) not null,
    size bigint not null,
    storage_path varchar(500) not null,
    created_at timestamp with time zone not null
);

create table duat_sequence (
    name varchar(50) primary key,
    last_value bigint not null,
    version bigint not null
);

insert into duat_sequence(name, last_value, version) values ('DEFAULT', 0, 0);

create index idx_duat_status on duat(status);
create index idx_duat_location on duat(provincia, distrito, bairro, numero_terreno);
create index idx_audit_duat_timestamp on audit_entry(duat_id, timestamp desc);
create index idx_document_duat on document_metadata(duat_id);
create index idx_refresh_token_user on refresh_token(user_id);

