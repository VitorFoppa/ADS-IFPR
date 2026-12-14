create database TrabalhoConsultas;
use TrabalhoConsultas;

-- Criação da tabela Departamentos (deve vir primeiro por causa da FK)
CREATE TABLE Departamentos (
    Codigo              INT             PRIMARY KEY,
    Nome                VARCHAR(50)     NOT NULL,
    Localizacao         VARCHAR(100),
    CodigoFuncionarioGerente INT        -- FK inserida depois (referência circular)
);

-- Criação da tabela Funcionarios
CREATE TABLE Funcionarios (
    Codigo              INT             PRIMARY KEY,
    PrimeiroNome        VARCHAR(50)     NOT NULL,
    SegundoNome         VARCHAR(50),
    UltimoNome          VARCHAR(50)     NOT NULL,
    DataNasci           DATE,
    CPF                 CHAR(11)        UNIQUE,
    RG                  VARCHAR(20),
    Endereco            VARCHAR(150),
    CEP                 CHAR(8),
    Cidade              VARCHAR(50),
    Fone                VARCHAR(15),
    CodigoDepartamento  INT,
    Funcao              VARCHAR(50),
    Salario             DECIMAL(10, 2),

    CONSTRAINT FK_Funcionario_Departamento
        FOREIGN KEY (CodigoDepartamento) REFERENCES Departamentos(Codigo)
);

-- Agora adicionamos a FK de gerente na tabela Departamentos
ALTER TABLE Departamentos
    ADD CONSTRAINT FK_Departamento_Gerente
        FOREIGN KEY (CodigoFuncionarioGerente) REFERENCES Funcionarios(Codigo);
        
-- Inserimos sem gerente primeiro (evita erro de FK, pois os funcionários ainda não existem)
INSERT INTO Departamentos (Codigo, Nome, Localizacao, CodigoFuncionarioGerente) VALUES
(1, 'Tecnologia da Informação', 'São Paulo',  NULL),
(2, 'Recursos Humanos',         'Curitiba',   NULL),
(3, 'Financeiro',               'Porto Alegre', NULL),
(4, 'Marketing',                'Rio de Janeiro', NULL);

INSERT INTO Funcionarios
    (Codigo, PrimeiroNome, SegundoNome, UltimoNome, DataNasci, CPF, RG,
     Endereco, CEP, Cidade, Fone, CodigoDepartamento, Funcao, Salario)
VALUES
(1,  'Carlos',   'Alberto',  'Silva',     '1985-03-12', '11122233344', '1234567',
     'Rua das Flores, 100',   '80010000', 'Curitiba',       '(41)99999-1111', 1, 'Analista',        4500.00),

(2,  'Mariana',  'Souza',    'Oliveira',  '1990-07-25', '22233344455', '2345678',
     'Av. Brasil, 200',       '01310100', 'São Paulo',      '(11)98888-2222', 2, 'Gestora de RH',   5200.00),

(3,  'Fernando', 'Luiz',     'Costa',     '1978-11-05', '33344455566', '3456789',
     'Rua XV de Novembro, 50','90010150', 'Porto Alegre',   '(51)97777-3333', 3, 'Contador',        6100.00),

(4,  'Juliana',  'Reis',     'Pereira',   '1995-01-18', '44455566677', '4567890',
     'Rua do Comércio, 300',  '20040020', 'Rio de Janeiro', '(21)96666-4444', 4, 'Analista',        3800.00),

(5,  'Roberto',  'Henrique', 'Martins',   '2000-09-30', '55566677788', '5678901',
     'Av. Paulista, 1500',    '01311200', 'São Paulo',      '(11)95555-5555', 1, 'Estagiário',      1800.00),

(6,  'Patrícia', NULL,       'Almeida',   '1988-04-14', '66677788899', '6789012',
     'Rua das Palmeiras, 77', '80020010', 'Curitiba',       '(41)94444-6666', 2, 'Assistente',      2500.00),

(7,  'Lucas',    'Gabriel',  'Fernandes', '1993-12-22', '77788899900', '7890123',
     'Rua Sete de Setembro, 9','90010020','Porto Alegre',   '(51)93333-7777', 3, 'Analista',        4100.00),

(8,  'Beatriz',  'Santos',   'Lima',      '1982-06-08', '88899900011', '8901234',
     'Av. Atlântica, 500',    '22010000', 'Rio de Janeiro', '(21)92222-8888', 4, 'Coordenadora',    7300.00);
     
UPDATE Departamentos SET CodigoFuncionarioGerente = 1 WHERE Codigo = 1; -- Carlos  → TI
UPDATE Departamentos SET CodigoFuncionarioGerente = 2 WHERE Codigo = 2; -- Mariana → RH
UPDATE Departamentos SET CodigoFuncionarioGerente = 3 WHERE Codigo = 3; -- Fernando → Financeiro
UPDATE Departamentos SET CodigoFuncionarioGerente = 8 WHERE Codigo = 4; -- Beatriz → Marketing


SELECT PrimeiroNome, UltimoNome
FROM Funcionarios
ORDER BY UltimoNome;

SELECT *
FROM Funcionarios
ORDER BY Cidade;

SELECT *
FROM Funcionarios
WHERE Salario > 3000.00
ORDER BY PrimeiroNome, SegundoNome, UltimoNome;

SELECT DataNasci, PrimeiroNome
FROM Funcionarios
ORDER BY DataNasci DESC;

SELECT PrimeiroNome, SegundoNome, Nome
FROM Funcionarios, Departamentos
WHERE Funcionarios.CodigoDepartamento = Departamentos.Codigo
ORDER BY PrimeiroNome;