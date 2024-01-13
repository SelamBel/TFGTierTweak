drop database tiertweak;
create database tiertweak;
use tiertweak;


drop table if exists users;
create table if not exists users(
	id int auto_increment not null,
	login varchar(50) not null,
	passwordHash binary(64) not null,
	firstName varchar(40) null,
	lastName varchar(40) null,
	primary key (id)
);

drop table if exists tier;
create table if not exists tier(
	id int auto_increment not null,
	id_user int not null,
	name varchar(50) not null,
	primary key (id, id_user),
	CONSTRAINT FK_idUserFromTier FOREIGN KEY (id_user)
    REFERENCES users(id)
);

drop table if exists atribute;
create table if not exists atribute(
	id int auto_increment not null,
	id_tier int not null,
	name varchar(50) not null,
	value varchar(50) not null,
	primary key (id, id_tier),
	CONSTRAINT FK_idTierFromAtribute FOREIGN KEY (id_tier)
    REFERENCES tier(id)
);

