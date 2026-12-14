-- a
CREATE DATABASE IF NOT EXISTS loja;
USE loja;

CREATE TABLE clientes (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    email VARCHAR(100),
    telefone VARCHAR(20),
    endereco VARCHAR(150)
);

CREATE TABLE produtos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    valor DECIMAL(10,2) NOT NULL,
    quantidade INT NOT NULL DEFAULT 0,
    descricao VARCHAR(255)
);

CREATE TABLE vendas (
    id INT AUTO_INCREMENT PRIMARY KEY,
    data_venda DATE NOT NULL,
    quantidade INT NOT NULL,
    id_cliente INT NOT NULL,
    id_produto INT NOT NULL,
    CONSTRAINT fk_vendas_cliente
        FOREIGN KEY (id_cliente) REFERENCES clientes(id),
    CONSTRAINT fk_vendas_produto
        FOREIGN KEY (id_produto) REFERENCES produtos(id)
);


-- b
INSERT INTO clientes (nome, email, telefone, endereco)
VALUES ('Floriano', 'floriano@email.com', '(45) 99999-1234', 'Rua das Flores, 100');

INSERT INTO produtos (nome, valor, quantidade, descricao) VALUES
('Notebook', 3500.00, 10, 'Notebook'),
('Mouse', 45.90, 100, 'Mouse'),
('Teclado', 220.00, 30, 'Teclado');

INSERT INTO vendas (data_venda, quantidade, id_cliente, id_produto)
VALUES ('2026-07-22', 1,
    (SELECT id FROM clientes WHERE nome = 'Floriano'),
    (SELECT id FROM produtos WHERE nome = 'Notebook')
);

-- c
SELECT nome, telefone
FROM clientes;

-- d
SELECT nome, quantidade
FROM produtos
ORDER BY quantidade DESC;

-- e  
SELECT nome
FROM produtos
WHERE id IN (
    SELECT id_produto
    FROM vendas
    WHERE id_cliente = 15
);