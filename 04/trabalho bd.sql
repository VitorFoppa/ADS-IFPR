create database TRABALHO_BD;

use TRABALHO_BD;

create table CLIENTE(
		IDCLIENTE int not null auto_increment,
        NOME varchar(100) not null,
        TELEFONE varchar(11) not null,
        EMAIL varchar(100),
        ENDEREÇO varchar(200) not null,
        CPF varchar(11) not null,
        primary key(IDCLIENTE)
);

create table ORDEM_SERVICO(
	IDORDEM int not null auto_increment,
    MODELO varchar(60) not null,
    FABRICACAO int,
    VALOR double,
    DEFEITO varchar(200) not null,
    primary key(IDORDEM)
);

create table PROGRESSO(
	ANDAMENTO varchar(20) not null,
    PAGAMENTO boolean not null,
    TECNICO varchar(100) not null,
    primary key(ANDAMENTO)
);

alter table ORDEM_SERVICO
ADD COLUMN ID_CLIENTE INT;

alter table ORDEM_SERVICO 
add constraint FK_IDCLIENTE 
foreign key(ID_CLIENTE) 
references CLIENTE(IDCLIENTE);

alter table ORDEM_SERVICO
ADD COLUMN ID_ANDAMENTO varchar(20);

alter table ORDEM_SERVICO 
add constraint FK_IDANDAMENTO 
foreign key(ID_ANDAMENTO) 
references PROGRESSO(ANDAMENTO);

alter table PROGRESSO
ADD COLUMN ID_ORDEM int;

alter table PROGRESSO
add constraint FK_ORDEM 
foreign key(ID_ORDEM) 
references ORDEM_SERVICO(IDORDEM);