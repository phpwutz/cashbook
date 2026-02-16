alter table if exists cashbook_entry add column cashbook_id bigint;
alter table if exists cashbook_entry add constraint FKovv6dtna0lbdl33w1h0dugdpd foreign key (cashbook_id) references cashbook;
