create table app_user (id bigint not null, password varchar(255), username varchar(255), primary key (id));
create sequence app_user_seq start with 1 increment by 50;
