alter table if exists cashbook add column currency_id bigint;
create table currency (id bigint not null, divisor integer, iso4217_name varchar(255), primary key (id));
create sequence currency_seq start with 1 increment by 50;
alter table if exists cashbook add constraint FK5o0le2dk2rpv2sspiugmnttgy foreign key (currency_id) references currency;
