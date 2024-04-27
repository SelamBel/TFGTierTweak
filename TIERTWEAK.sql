drop database tiertweak;
create database tiertweak;
use tiertweak;

CREATE TABLE IF NOT EXISTS Campos (
	id int AUTO_INCREMENT NOT NULL UNIQUE,
	id_plantilla int NOT NULL,
	id_type int NOT NULL,
	nombre int NOT NULL DEFAULT 0,
	weight decimal,
	PRIMARY KEY (id)
);

CREATE TABLE IF NOT EXISTS Plantilla (
	id int AUTO_INCREMENT NOT NULL UNIQUE,
	id_usuario int NOT NULL,
	name varchar(255) NOT NULL,
	fecha_creacion date NOT NULL,
	PRIMARY KEY (id)
);

CREATE TABLE IF NOT EXISTS Tier (
	id int AUTO_INCREMENT NOT NULL UNIQUE,
	id_plantilla int NOT NULL,
	id_usuario int NOT NULL,
	PRIMARY KEY (id)
);

CREATE TABLE IF NOT EXISTS Tier_Values (
	id int AUTO_INCREMENT NOT NULL UNIQUE,
	id_tier int NOT NULL,
	id_campo int NOT NULL,
	value varchar(255) NOT NULL,
	PRIMARY KEY (id)
);

CREATE TABLE IF NOT EXISTS Usuarios (
	id int AUTO_INCREMENT NOT NULL UNIQUE,
	name varchar(255) NOT NULL,
	email varchar(255) NOT NULL,
	password varchar(255) NOT NULL,
	PRIMARY KEY (id)
);

CREATE TABLE IF NOT EXISTS CamposType (
	id int AUTO_INCREMENT NOT NULL UNIQUE,
	type_name varchar(255) NOT NULL UNIQUE,
	campo_constraint varchar(255) NOT NULL,
	PRIMARY KEY (id)
);

ALTER TABLE Campos ADD CONSTRAINT Campos_fk1 FOREIGN KEY (id_plantilla) REFERENCES Plantilla(id);

ALTER TABLE Campos ADD CONSTRAINT Campos_fk2 FOREIGN KEY (id_type) REFERENCES CamposType(id);
ALTER TABLE Plantilla ADD CONSTRAINT Plantilla_fk1 FOREIGN KEY (id_usuario) REFERENCES Usuarios(id);
ALTER TABLE Tier ADD CONSTRAINT Tier_fk1 FOREIGN KEY (id_plantilla) REFERENCES Plantilla(id);

ALTER TABLE Tier ADD CONSTRAINT Tier_fk2 FOREIGN KEY (id_usuario) REFERENCES Usuarios(id);
ALTER TABLE Tier_Values ADD CONSTRAINT Tier_Values_fk1 FOREIGN KEY (id_tier) REFERENCES Tier(id);

ALTER TABLE Tier_Values ADD CONSTRAINT Tier_Values_fk2 FOREIGN KEY (id_campo) REFERENCES Campos(id);

