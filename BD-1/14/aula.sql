create database if not exists aulaBD10;
use aulaBD10

create table turma(
id_turma int not null,
disciplina varchar(20) not null
);

create table professor(
nome_professor varchar(30) not null,
disciplina varchar(20) not null
);


insert into turma(id_turma, disciplina) values(1, "matematica");
insert into turma(id_turma, disciplina) values(1, "portugues");
insert into turma(id_turma, disciplina) values(2, "matematica");
insert into turma(id_turma, disciplina) values(2, "fisica");
insert into turma(id_turma, disciplina) values(3, "portugues");
insert into turma(id_turma, disciplina) values(4, "biologia");

select * from turma;


insert into professor(nome_professor, disciplina) values("paulo", "portugues");
insert into professor(nome_professor, disciplina) values("fabio", "biologia");
insert into professor(nome_professor, disciplina) values("ana", "quimica");
insert into professor(nome_professor, disciplina) values("luana", "matematica");


select * from professor;

select * 
from turma, professor
where turma.disciplina = professor.disciplina;

select *
from turma join professor on
turma.disciplina = professor.disciplina;

select *
from turma left join professor on
turma.disciplina = professor.disciplina;

select *
from turma right join professor on
turma.disciplina = professor.disciplina;


select *
from turma left join professor on
turma.disciplina = professor.disciplina
union
select *
from turma right join professor on
turma.disciplina = professor.disciplina;

