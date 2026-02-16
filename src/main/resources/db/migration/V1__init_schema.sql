BEGIN;
create table cashbook (id bigint not null, name varchar(255), primary key (id));
create table cashbook_entry (id bigint not null, amount_in integer not null, amount_out integer not null, calday integer not null, calmonth integer not null, calyear integer not null, description varchar(255), primary key (id));
create sequence cashbook_entry_seq start with 1 increment by 50;
create sequence cashbook_seq start with 1 increment by 50;
COMMIT;