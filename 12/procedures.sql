create database aulaprocedure;
use aulaprocedure;

create table Funcionario(
	id_funcionario int not null auto_increment,
    nome varchar(40) not null,
    salario int not null,
    primary key(id_funcionario)
);

insert into Funcionario(nome, salario) values
("João Paulo", 1000),
("Daniel Silva", 1000),
("Axel Manoel", 3200),
("Slash Madureira", 4350);

select * from Funcionario;


delimiter $$
create procedure aumenta_salario(idf int)
begin
	update Funcionario set salario = salario + 300
    where Funcionario.id_funcionario = idf;
end $$
delimiter ;

call aumenta_salario(2);


delimiter $$
create procedure selecionar_funcionarios(in quantidade int)
begin
	select * from Funcionario
    limit quantidade;
end $$
delimiter ;

call selecionar_funcionarios(3);


delimiter $$
create procedure verificar_quantidade_funcionarios(out quantidade int)
begin
	select count(*) into quantidade from Funcionario;
end $$
delimiter ;

call verificar_quantidade_funcionarios(@total);

select @total;