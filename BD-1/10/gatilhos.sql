create database aulagatilhos;
use aulagatilhos;

create table produtos(
	referencia int not null,
    descricao varchar(50) not null,
    estoque int not null default 0,
    primary key(referencia)
);

insert into produtos(referencia, descricao, estoque)
values (1, "feijao", 10),
(2, "arroz", 5),
(3, "farinha", 15);

create table itensvenda(
	venda int not null,
    produto int not null,
    quantidade int not null,
    primary key(venda),
    constraint FK_Venda_Produto foreign key(produto) references produtos(referencia)
    );
    
delimiter $
create trigger tgr_itensvenda_insert after insert 
on itensvenda
for each row
begin
update produtos set estoque = estoque - new.quantidade
where referencia = NEW.produto;
end$
delimiter ;

INSERT INTO itensvenda(venda, produto, quantidade) values(1, 1, 3);


delimiter $
create trigger tgr_itensvenda_delete after delete on itensvenda
for each row
begin
	update produtos set estoque = estoque + old.quantidade
    where referencia = old.produto;
end$
delimiter ;

set sql_safe_updates=0;

delete from itensvenda where venda = 1 and produto = 1;

select * from produtos;

INSERT INTO itensvenda(venda, produto, quantidade) values(1, 1, 11);


