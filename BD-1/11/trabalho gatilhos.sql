create database sistemaBiblioteca;
use sistemaBiblioteca;

create table livros(
	referencia int not null,
    titulo varchar(50) not null,
    autor varchar(50) not null,
    estatus varchar(50),
    primary key(referencia)
);

insert into livros(referencia, titulo, autor, estatus)
values(1, 'Dom Casmurro', 'Machado de Assis', 'disponivel'),
(2, 'O Cortiço', 'Aluísio Azevedo', 'disponivel'),
(3, '1984', 'George Orwell', 'disponivel');

create table emprestimos(
	referencia int auto_increment,
    id int,
    nome varchar(50) not null,
    telefone varchar(11) not null,
    dataEmprestimo date,
    dataDevolucao date,
    primary key(referencia),
    constraint FK_Emprestimo_Livro foreign key(id) references livros(referencia)
);

delimiter $
create trigger tgr_emprestimo_insert after insert 
on emprestimos
for each row
begin
		update livros set estatus = 'emprestado'
		where referencia = new.id;
end$
delimiter ;

delimiter $
create trigger tgr_devolucao_update after update 
on emprestimos
for each row
begin
	update livros set estatus = 'disponivel'
	where referencia = new.id;
end$
delimiter ;
