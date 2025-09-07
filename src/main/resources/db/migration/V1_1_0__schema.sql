drop table if exists users;
create table if not exists users (
    id int primary key auto_increment,
    surname varchar(50),
    first_name varchar(50),
    email_address varchar(50),
    password varchar(50),
    enabled bit not null
);