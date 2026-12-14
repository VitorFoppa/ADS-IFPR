create database aulafk;

use aulafk;

create table contato(
	idcontato int not null auto_increment,
    nome varchar(30) not null,
    sobrenome varchar(30) not null,
    email varchar(100) not null,
    primary key(idcontato)
);

desc contato;


create table telefone(
	idtelefone int not null auto_increment,
    ddd varchar(2) not null,
    numero varchar(9) not null,
    idcont int not null,
    primary key(idtelefone),
    constraint FK_contato foreign key(idcont) references contato(idcontato)    
);

insert into contato(nome, sobrenome, email)
values("jogao", "dasilva", "joao.silva@contato.ocm");

desc contato

select * from contato;

insert into telefone(ddd, numero, idcont)
values("45", "33446789", 1);

select * from telefone;

insert into contato(nome, sobrenome, email)
values("maria", "flroeist", "maria123@contato.com)");

insert into telefone(ddd, numero, idcont)
values("47", "942342259", 2);

select contato.nome, contato.sobrenome, telefone.ddd, telefone.numero
from contato, telefone
where contato.idcontato = telefone.idcont and contato.idcontato = 2;

