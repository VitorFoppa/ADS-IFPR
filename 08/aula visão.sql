create database aulaview;
use aulaview;

create table AUTOR(
	id_autor int not null auto_increment,
    nome varchar(40) not null,
    sobrenome varchar(40) not null,
    nacionalidade varchar(40) null,
    estilo varchar(40) null,
    primary key(id_autor)
);

insert into AUTOR(nome, sobrenome, nacionalidade, estilo)
values ('Machado', 'de Assis', 'brasileira', 'romance'),
('karl', 'marx', 'alemã', 'filosofia'),
('adam', 'smith', 'escocesa', 'filosofia'),
('shamkant', 'navathe', 'estadounidense', 'banco de dados');

create table LIVROS(
	id_livro int not null auto_increment,
    titulo varchar(100) not null,
    ano int(4) not null,
    edicao int(3) null,
    isbn varchar(30) null,
    estilo varchar(40) null,
    id_autor int not null,
    primary key(id_livro),
    constraint fk_autor foreign key(id_autor) references AUTOR(id_autor)
);

insert into LIVROS(titulo, ano, estilo, id_autor)
values('DOM CASMURRO', 1899, 'ROMANCE', 1),
('MEMORIAS POSTUMAS DE BRAZ CUBAS', 1881, 'ROMANCE', 1),
('O CAPITAL', 1867, 'FILOSOFIA', 2),
('UMA CONTRIBUIÇÃO PARA A CRITICA DA ECONOMIA POLITICA', 1859, 'FILOSOFIA', 2),
('A RIQUEZA DAS NAÇÕES', 1776, 'FILOSOFIA', 3),
('TEORIA DOS SENTIMENTOS MORAIS', 1759, 'FILOSOFIA', 3),
('SISTEMAS DE BANCO DE DADOS', 2003, 'BANCO DE DADOS', 4),
('FUNDAMENTS OF DATABASE SYSTEM', 2017, 'BANCO DE DADOS', 4)

CREATE VIEW VW_LIVROSAUTORES AS
SELECT LIVROS.titulo AS LIVRO, AUTOR.nome AS AUTOR
FROM LIVROS INNER JOIN AUTOR
ON LIVROS.id_autor = AUTOR.id_autor;

select * from VW_LIVROSAUTORES ORDER BY AUTOR

CREATE VIEW VW_LIVROSALEMAES AS
SELECT LIVROS.titulo as LIVRO
FROM LIVROS,AUTOR
WHERE LIVROS.id_autor = AUTOR.id_autor and AUTOR.nacionalidade = 'alemã';

select * from VW_LIVROSALEMAES;

insert into LIVROS(titulo, ano, estilo, id_autor)
values('teste livro', 1999, 'ROMANCE', 2);

