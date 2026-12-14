# T4 - Demonstrações de Python com Docker

Este projeto contém três demonstrações práticas desenvolvidas em Python. O ambiente Docker permite executar os programas sem precisar instalar Python ou configurar dependências na máquina.

## 1. Estrutura do projeto

```text
T4_Python/
│
├── Demonstracao/
│   ├── multiplicacao_matrizes.py
│   ├── media_vetor.py
│   └── cadastro_registro_arquivos.py
│
├── docker/
│   ├── Dockerfile
│   ├── compose.yaml
│   └── .dockerignore
│
└── README.md
```

## 2. Pré-requisitos

Para executar as demonstrações em ambiente Linux, é necessário:

- Linux (Ubuntu, Linux Mint ou distribuição compatível).
- Docker Engine instalado.
- Docker Compose instalado.
- Conexão com a internet na primeira construção da imagem.

**Observação:** Não é necessário instalar Python na máquina, pois ele será executado dentro do container Docker.

## 3. Preparando o ambiente

Abra o terminal e acesse a pasta `docker` do projeto:

```bash
cd T4_Python/docker
```

Verifique se o Docker está instalado:

```bash
docker --version
```

Verifique o Docker Compose:

```bash
docker-compose --version
```

Se os comandos retornarem as respectivas versões, o ambiente está pronto.

Caso o Docker não esteja iniciado, execute:

```bash
sudo systemctl start docker
```

Se ocorrer um erro de permissão ao executar os comandos Docker, utilize `sudo` antes dos comandos ou configure seu usuário para acessar o Docker sem privilégios administrativos.

## 4. Construindo a imagem Docker

Antes de executar as demonstrações pela primeira vez, é necessário construir a imagem que contém o ambiente Python.

Dentro da pasta `docker`, execute:

```bash
docker compose build

-------------------
OU
-------------------

docker-compose build
```

Esse processo baixa a imagem oficial do Python e prepara o ambiente de execução.

A construção precisa ser realizada apenas uma vez, desde que o Dockerfile não seja alterado e a imagem permaneça disponível na máquina.

## 5. Executando as demonstrações

Depois de construir a imagem, os programas podem ser executados individualmente.

### Demonstração 1 - Multiplicação de matrizes

```bash
docker compose run --rm python python multiplicacao_matrizes.py

------------------------
OU
------------------------

docker-compose run --rm python python multiplicacao_matrizes.py
```

O programa solicita as dimensões e os valores das matrizes A e B, realiza a multiplicação e apresenta a matriz resultante.

### Demonstração 2 - Média de um vetor

```bash
docker compose run --rm python python media_vetor.py


-----------------------
OU
-----------------------


docker-compose run --rm python python media_vetor.py
```

O programa recebe uma sequência de números e apresenta:

- Média dos elementos.
- Maior valor.
- Menor valor.
- Elementos acima da média.

### Demonstração 3 - Cadastro e registro em arquivos

```bash
docker compose run --rm python python cadastro_registro_arquivos.py

-----------------------------
OU
-----------------------------

docker-compose run --rm python python cadastro_registro_arquivos.py
```

O programa permite cadastrar alunos, armazenar seus dados em um arquivo de texto (`alunos.txt`), realizar a leitura dos registros e apresentar os alunos com nota igual ou superior a 6,0.

## 6. Armazenamento dos arquivos

A pasta `Demonstracao` é compartilhada entre o computador e o container Docker por meio de um volume.

Isso significa que os arquivos gerados durante a execução permanecem disponíveis no computador, mesmo após o encerramento do container.

Por exemplo, o arquivo:

```text
Demonstracao/alunos.txt
```

será criado diretamente na pasta do projeto.

## 7. Encerrando a execução

Os comandos utilizam a opção `--rm`, que remove automaticamente o container após o encerramento do programa.

Não é necessário executar comandos adicionais para remover os containers.

## 8. Observações importantes

- Cada demonstração pode ser executada independentemente.
- Não é necessário instalar Python ou bibliotecas adicionais.
- Os programas são interativos e recebem dados pelo terminal.
- A imagem Docker construída fica armazenada localmente.
- A primeira construção da imagem exige conexão com a internet.
- Os comandos apresentados devem ser executados dentro da pasta `docker`.

---


**Tecnologia de conteinerização:** Docker  
**Versão do Python no container:** 3.12  
