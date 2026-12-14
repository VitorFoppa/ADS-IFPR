/*CRIANDO A BASE DE DADOS*/
create database if not exists aulabd;

/*EXCLUINDO A BASE DE DADOS*/
drop database auladb;

use aulabd;

create table contatos(
	nome varchar(50) not null,
    telefone varchar(25) not null
);

drop table contatos;




create table contatos(
	idContato int not null auto_increment,
    nome varchar(20) not null,
    sobrenome varchar(30) not null,
    ddd int(2) not null,
    telefone varchar(9) not null,
    data_nasc date null,
    email varchar(30) null,
    primary key(idContato)
);

desc contatos;

insert into contatos(nome, sobrenome, ddd, telefone, data_nasc, email)
values("joaqun", "siaa", 45, "32313341", "2100-12-30", "joaqui@teste.com");

select * from contatos;

alter table contatos
add ativo smallint null after email;

update contatos
set ativo = 1 where idContato = 3;