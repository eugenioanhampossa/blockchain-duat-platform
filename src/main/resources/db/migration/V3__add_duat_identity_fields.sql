alter table duat
    add column nuit varchar(9),
    add column identity_card varchar(13);

alter table duat
    add constraint ck_duat_nuit_format
        check (nuit is not null and nuit ~ '^[0-9]{9}$') not valid,
    add constraint ck_duat_identity_card_format
    check (identity_card is not null and identity_card ~ '^[0-9]{12}[A-Za-z]$') not valid;
