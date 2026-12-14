create database jogos;
use jogos;

create table Partida(
	id_partida int not null auto_increment, 
    nome_jogo varchar(100) not null, 
    fornecedor_jogo varchar(50) not null, 
    hora_inicio time not null, 
    hora_fim time, 
    num_jogadores int,
    primary key(id_partida)
);

create table Jogador(
	id_jogador int not null auto_increment, 
    nome_jogador varchar(50) not null, 
    nivel_jogador int not null,
    primary key(id_jogador)
);

create table JogandoPartida(
	id_jogando_partida int not null auto_increment,
	id_jogador int not null, 
    id_partida int not null, 
    hora_entrada time not null, 
    hora_saida time,
    primary key(id_jogando_partida),
    foreign key (id_jogador) references Jogador(id_jogador),
    foreign key (id_partida) references Partida(id_partida)
);

INSERT INTO Jogador (nome_jogador, nivel_jogador) VALUES
('Carlos Silva', 10),
('João Santos', 7),
('Marcos Oliveira', 15),
('Pedro Souza', 5),
('Lucas Ferreira', 12);

INSERT INTO Partida 
(nome_jogo, fornecedor_jogo, hora_inicio,  num_jogadores) 
VALUES
('Counter-Strike 2', 'Valve', '19:00:00', 5),
('League of Legends', 'Riot Games', '20:00:00', 5),
('Valorant', 'Riot Games', '21:00:00', 5),
('Minecraft', 'Mojang', '18:30:00',  4),
('Fortnite', 'Epic Games', '22:00:00', 3);

INSERT INTO JogandoPartida
(id_jogador, id_partida, hora_entrada, hora_saida)
VALUES
(1, 1, '19:00:00', '20:30:00'),
(2, 1, '19:05:00', '20:30:00'),
(3, 1, '19:00:00', '20:20:00'),
(4, 1, '19:10:00', '20:30:00'),

(1, 2, '20:00:00', '21:15:00'),
(3, 2, '20:05:00', '21:15:00'),
(5, 2, '20:00:00', '21:10:00'),

(2, 3, '21:00:00', '22:00:00'),
(4, 3, '21:05:00', '21:55:00'),
(5, 3, '21:00:00', '22:00:00'),

(1, 4, '18:30:00', '20:00:00'),
(2, 4, '18:35:00', '19:50:00'),
(4, 4, '18:30:00', '20:00:00'),

(3, 5, '22:00:00', '23:30:00'),
(5, 5, '22:05:00', '23:30:00');

CREATE VIEW jogadores_partidas AS
SELECT 
    Jogador.nome_jogador,
    Partida.nome_jogo
FROM JogandoPartida
INNER JOIN Jogador
    ON JogandoPartida.id_jogador = Jogador.id_jogador
INNER JOIN Partida
    ON JogandoPartida.id_partida = Partida.id_partida;
    
SELECT * FROM jogadores_partidas;

delimiter $$
create procedure inserir_player(IN id_jogador_informado INT, IN id_partida_informada INT,
    IN hora_entrada_informada TIME)
BEGIN
    INSERT INTO JogandoPartida (id_jogador, id_partida, hora_entrada)
    VALUES (id_jogador_informado, id_partida_informada, hora_entrada_informada    );
END $$
delimiter ;

CALL inserir_player(1, 1, '14:30:00');

DELIMITER $$
CREATE TRIGGER aumentar_jogadores
AFTER INSERT ON JogandoPartida
FOR EACH ROW
BEGIN
    UPDATE Partida
    SET num_jogadores = num_jogadores + 1
    WHERE id_partida = NEW.id_partida;
END $$
DELIMITER ;

CALL inserir_player(2, 2, '20:10:00');

SELECT * FROM Partida;

DELIMITER $$
CREATE PROCEDURE finalizar_participacao(
    IN id_jogador_informado INT,
    IN id_partida_informada INT,
    IN hora_saida_informada TIME
)
BEGIN
    UPDATE JogandoPartida
    SET hora_saida = hora_saida_informada
    WHERE id_jogador = id_jogador_informado
      AND id_partida = id_partida_informada
      AND hora_saida IS NULL;
END $$
DELIMITER ;


DELIMITER $$
CREATE TRIGGER diminuir_jogadores
AFTER UPDATE ON JogandoPartida
FOR EACH ROW
BEGIN
        UPDATE Partida
        SET num_jogadores = num_jogadores - 1
        WHERE id_partida = NEW.id_partida;
END $$
DELIMITER ;

CALL finalizar_participacao(1, 1, '21:00:00');

SELECT * FROM JogandoPartida;

SELECT * FROM Partida;