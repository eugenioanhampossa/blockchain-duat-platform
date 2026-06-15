create table citizen (
    id uuid primary key,
    full_name varchar(255) not null,
    nuit varchar(9),
    identity_card varchar(13),
    created_at timestamp with time zone not null,
    updated_at timestamp with time zone not null,
    constraint ck_citizen_nuit_format check (nuit is null or nuit ~ '^[0-9]{9}$'),
    constraint ck_citizen_identity_card_format check (identity_card is null or identity_card ~ '^[0-9]{12}[A-Za-z]$'),
    constraint uk_citizen_nuit unique (nuit),
    constraint uk_citizen_identity_card unique (identity_card)
);

insert into citizen (id, full_name, nuit, identity_card, created_at, updated_at)
select (
           substr(md5('citizen:' || coalesce(d.nuit, d.identity_card, d.id::text)), 1, 8) || '-' ||
           substr(md5('citizen:' || coalesce(d.nuit, d.identity_card, d.id::text)), 9, 4) || '-' ||
           substr(md5('citizen:' || coalesce(d.nuit, d.identity_card, d.id::text)), 13, 4) || '-' ||
           substr(md5('citizen:' || coalesce(d.nuit, d.identity_card, d.id::text)), 17, 4) || '-' ||
           substr(md5('citizen:' || coalesce(d.nuit, d.identity_card, d.id::text)), 21, 12)
       )::uuid,
       d.nome_titular,
       d.nuit,
       d.identity_card,
       d.created_at,
       d.updated_at
from duat d
on conflict do nothing;

alter table duat
    drop constraint if exists uk_duat_nuit,
    drop constraint if exists ck_duat_nuit_format,
    drop constraint if exists ck_duat_identity_card_format;

alter table duat
    add column citizen_id uuid;

update duat d
set citizen_id = c.id
from citizen c
where (d.nuit is not null and c.nuit = d.nuit)
   or (d.nuit is null and d.identity_card is not null and c.identity_card = d.identity_card)
   or (
       d.nuit is null
       and d.identity_card is null
       and c.id = (
           substr(md5('citizen:' || d.id::text), 1, 8) || '-' ||
           substr(md5('citizen:' || d.id::text), 9, 4) || '-' ||
           substr(md5('citizen:' || d.id::text), 13, 4) || '-' ||
           substr(md5('citizen:' || d.id::text), 17, 4) || '-' ||
           substr(md5('citizen:' || d.id::text), 21, 12)
       )::uuid
   );

alter table duat
    alter column citizen_id set not null,
    add constraint fk_duat_citizen foreign key (citizen_id) references citizen(id);

create index idx_duat_citizen on duat(citizen_id);
create index idx_citizen_full_name on citizen(full_name);

alter table duat
    drop column nome_titular,
    drop column nuit,
    drop column identity_card;
