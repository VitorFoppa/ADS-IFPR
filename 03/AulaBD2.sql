create database biblioteca;

use biblioteca;

create table autor(
	idAutor int not null auto_increment,
    nomeAutor varchar(100) not null,
    paisOrigem varchar(100) not null,
    primary key(idAutor)
);

create table usuario(
	idUsuario int not null auto_increment,
    nomeUsuario varchar(100) not null,
    cpf varchar(11) not null,
    email varchar(100) not null,
    primary key(idUsuario)
);

create table livro(
	idLivro int not null auto_increment,
    tituloLivro varchar(100) not null,
    anoLivro int not null,
    numPaginas int not null,
    idAut int not null,
    primary key(idLivro),
    constraint FK_Autor foreign key(idAut) references autor(idAutor)
);

create table emprestimo(
	idEmprestimo int not null auto_increment,
    dataEmprestimo date not null,
    dataDevolucao date not null,
    idLivro int not null,
    idUsuario int not null,
    primary key(idEmprestimo),
    constraint FK_livro foreign key(idLivro) references livro(idLivro),
    constraint FK_usuario foreign key(idUsuario) references usuario(IdUsuario)
);

insert into autor(nomeAutor, paisOrigem)
values("franco cunha", "Bolivia");

insert into livro(tituloLivro, anoLivro, numPaginas, idAut)
values("nada feito", 2040, 5000, 2);

insert into livro(tituloLivro, anoLivro, numPaginas, idAut)
values("o alienista", 1950, 550, 1);

insert into usuario(nomeUsuario, cpf, email)
values("josefina tortes", "64398296", "josefinat@email.com");

insert into emprestimo(dataEmprestimo, dataDevolucao, idLivro, idUsuario)
values("2026-05-06", "2026-05-12", 2, 2);

select * from emprestimo;