alter table duat
    alter column numero_duat type varchar(120) using numero_duat::text;

drop table if exists duat_sequence;
