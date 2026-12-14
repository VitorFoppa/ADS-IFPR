create database exerciciovisao;
use exerciciovisao;

create table CLIENTE(
	id_cliente int not null auto_increment,
    nome varchar(40) not null,
    sobrenome varchar(40) not null,
    endereco varchar(40) null,
    telefone int(9) null,
    primary key(id_cliente)
);

insert into CLIENTE(nome, sobrenome, endereco, telefone)
values ('Irineu', 'Souza', 'Rua de baixo', 999999999),
('João', 'Silva', 'Rua de cima', 888888888),
('Maria', 'Campos', 'Rua do meio', 777777777);

create table EQUIPAMENTO(
	id_equipamento int not null auto_increment,
    nome varchar(100) not null,
    ordemServico int not null,
    estatus varchar(30) null,
    id_cliente int not null,
    primary key(id_equipamento),
    constraint fk_cliente foreign key(id_cliente) references CLIENTE(id_cliente)
);

insert into EQUIPAMENTO(nome, ordemServico, estatus, id_cliente)
values ('tv', 00001, 'finalizado', 1),
('geladeira', 00002, 'em analise', 2),
('computador', 00003, 'aguardando inicio', 3);

CREATE VIEW VW_NOMEEQUIPAMENTO AS
SELECT CLIENTE.nome AS CLIENTE, EQUIPAMENTO.nome AS EQUIPAMENTO
FROM EQUIPAMENTO INNER JOIN CLIENTE
ON EQUIPAMENTO.id_cliente = CLIENTE.id_cliente;

select * from VW_NOMEEQUIPAMENTO ORDER BY CLIENTE;

CREATE VIEW VW_AGUARDANDOMANUTENCAO AS
SELECT EQUIPAMENTO.ordemServico as ORDEMSERVICO, EQUIPAMENTO.nome as EQUIPAMENTO
FROM EQUIPAMENTO
WHERE EQUIPAMENTO.estatus = 'aguardando inicio';

select * from VW_AGUARDANDOMANUTENCAO ORDER BY ORDEMSERVICO;

CREATE VIEW VW_CLIENTESATENDIDOS AS
SELECT CLIENTE.nome AS CLIENTE, EQUIPAMENTO.nome as EQUIPAMENTO
FROM EQUIPAMENTO, CLIENTE
WHERE EQUIPAMENTO.id_cliente = CLIENTE.id_cliente and EQUIPAMENTO.estatus = 'finalizado';

select * from VW_CLIENTESATENDIDOS ORDER BY CLIENTE;

SELECT CLIENTE, COUNT(EQUIPAMENTO) AS QUANTIDADE_EQUIPAMENTOS
FROM VW_NOMEEQUIPAMENTO
GROUP BY CLIENTE;
