create database aulabd;

use aulabd;

create table Alunosbd(
idAluno int,
nomeAluno varchar(100),
emailAluno varchar(100),
turmaAluno varchar(10)
);

insert into Alunosbd(idAluno, nomeAluno, emailAluno, turmaAluno)
values (1, "Fulando de Ciclano", "fulano@email.com", "1 atas");

select * from Alunosbd;

insert into Alunosbd(idAluno, nomeAluno, emailAluno, turmaAluno)
values (2, "Joazinho","joazinho@email.com", "2 atas");

SET SQL_SAFE_UPDATES = 0;

update Alunosbd
set emailAluno = "beltrano.ciclano@teste.com.br"
where idAluno = 2;

delete from Alunosbd
where idAluno = 1;

