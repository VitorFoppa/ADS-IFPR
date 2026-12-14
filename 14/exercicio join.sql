CREATE TABLE Cliente (
  id_cliente INT PRIMARY KEY,
  nome VARCHAR(100),
  cidade VARCHAR(50),
  id_vendedor INT
);

CREATE TABLE Vendedor (
  id_vendedor INT PRIMARY KEY,
  nome_vendedor VARCHAR(100),
  comissao DECIMAL(5,2)
);

CREATE TABLE Produto (
  id_produto INT PRIMARY KEY,
  nome_produto VARCHAR(100),
  preco DECIMAL(10,2),
  id_fornecedor INT
);

CREATE TABLE Fornecedor (
  id_fornecedor INT PRIMARY KEY,
  nome_fornecedor VARCHAR(100),
  cidade VARCHAR(50)
);

CREATE TABLE Pedido (
  id_pedido INT PRIMARY KEY,
  id_cliente INT,
  data_pedido DATE,
  FOREIGN KEY (id_cliente) REFERENCES Cliente(id_cliente)
);

CREATE TABLE Item_Pedido (
  id_pedido INT,
  id_produto INT,
  quantidade INT,
  PRIMARY KEY (id_pedido, id_produto)
);


SELECT Cliente.nome, Vendedor.nome_vendedor
FROM Cliente INNER JOIN Vendedor ON 
Cliente.id_vendedor = Vendedor.id_vendedor;


SELECT Produto.nome_produto, Fornecedor.nome_fornecedor
FROM Produto INNER JOIN Fornecedor ON 
Produto.id_fornecedor = Fornecedor.id_fornecedor;

SELECT Pedido.id_pedido, Cliente.nome, Pedido.data_pedido
FROM Pedido INNER JOIN Cliente ON 
Pedido.id_cliente = Cliente.id_cliente;

SELECT Cliente.nome, Pedido.data_pedido, Produto.nome_produto
FROM Pedido
INNER JOIN Cliente     ON 
Pedido.id_cliente = Cliente.id_cliente
INNER JOIN Item_Pedido ON 
Pedido.id_pedido = Item_Pedido.id_pedido
INNER JOIN Produto     ON 
Item_Pedido.id_produto = Produto.id_produto;

SELECT Cliente.nome, Pedido.data_pedido
FROM Cliente LEFT JOIN Pedido ON 
Cliente.id_cliente = Pedido.id_cliente;

SELECT Vendedor.nome_vendedor, Cliente.nome
FROM Vendedor LEFT JOIN Cliente ON 
Vendedor.id_vendedor = Cliente.id_vendedor;

SELECT Produto.nome_produto, Item_Pedido.quantidade
FROM Produto LEFT JOIN Item_Pedido ON 
Produto.id_produto = Item_Pedido.id_produto;

SELECT Fornecedor.nome_fornecedor, Produto.nome_produto
FROM Fornecedor LEFT JOIN Produto ON 
Fornecedor.id_fornecedor = Produto.id_fornecedor;

SELECT Cliente.nome, Produto.nome_produto, Item_Pedido.quantidade, Pedido.data_pedido
FROM Pedido
INNER JOIN Cliente     ON 
Pedido.id_cliente = Cliente.id_cliente
INNER JOIN Item_Pedido ON 
Pedido.id_pedido = Item_Pedido.id_pedido
INNER JOIN Produto     ON 
Item_Pedido.id_produto = Produto.id_produto;

SELECT Cliente.nome, Vendedor.nome_vendedor, Produto.nome_produto, Fornecedor.nome_fornecedor
FROM Pedido
INNER JOIN Cliente     ON 
Pedido.id_cliente = Cliente.id_cliente
INNER JOIN Vendedor    ON 
Cliente.id_vendedor = Vendedor.id_vendedor
INNER JOIN Item_Pedido ON 
Pedido.id_pedido = Item_Pedido.id_pedido
INNER JOIN Produto     ON 
Item_Pedido.id_produto = Produto.id_produto
INNER JOIN Fornecedor  ON 
Produto.id_fornecedor = Fornecedor.id_fornecedor;

SELECT Pedido.id_pedido, Cliente.nome, Produto.nome_produto, Fornecedor.nome_fornecedor
FROM Pedido
INNER JOIN Cliente     ON 
Pedido.id_cliente = Cliente.id_cliente
INNER JOIN Item_Pedido ON 
Pedido.id_pedido = Item_Pedido.id_pedido
INNER JOIN Produto     ON 
Item_Pedido.id_produto = Produto.id_produto
INNER JOIN Fornecedor  ON 
Produto.id_fornecedor = Fornecedor.id_fornecedor
WHERE Cliente.cidade = 'Recife';

