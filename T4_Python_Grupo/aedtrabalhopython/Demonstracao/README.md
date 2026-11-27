# Demonstrações em Python

Três programas de exemplo em Python, comentados em comparação com Java, para
demonstrar leitura de dados, listas, matrizes, registros e arquivos.

| Arquivo | O que faz | Conceitos |
|---|---|---|
| `media_vetor.py` | Lê `n` números reais e mostra a média, o maior, o menor e os valores acima da média | listas, laços, `try/except`, compreensão de lista |
| `multiplicacao_matrizes.py` | Lê duas matrizes A (m x n) e B (n x p) e mostra o produto C = A x B | lista de listas, laços aninhados, cláusula de guarda |
| `cadastro_alunos.py` | Cadastra alunos (nome, matrícula e nota), grava em arquivo, lê de volta e mostra os aprovados (nota >= 6,0) | `dataclass`, arquivos com `with`, desempacotamento |

Todos usam apenas a biblioteca padrão do Python. Não há nada para instalar.

## Requisitos

- **Execução local:** Python 3.8 ou superior (testado com 3.12).
- **Execução com Docker:** Docker instalado (veja a seção [Docker](#execução-com-docker)).

## Execução local

Abra um terminal na pasta dos programas e rode:

```bash
python3 media_vetor.py
python3 multiplicacao_matrizes.py
python3 cadastro_alunos.py
```


## Execução com Docker

### 1. Construir a imagem

Na pasta que contém o `Dockerfile` e os `.py`:

```bash
docker build -t demonstracao .
```



### 2. Rodar os programas

Os programas leem dados do teclado com `input()`, então o `-it` é obrigatório.
O `--rm` apaga o container quando o programa termina.

```bash
docker run -it --rm demonstracao                               # media_vetor.py (padrão)

docker run -it --rm demonstracao multiplicacao_matrizes.py

docker run -it --rm demonstracao cadastro_alunos.py
```

O argumento depois do nome da imagem é o programa a executar.



## Exemplos de uso

### `media_vetor.py`

Aceita vírgula ou ponto como separador decimal.

```
Quantos números? 4
Número 1: 7,5
Número 2: 8
Número 3: 5
Número 4: 10

Média: 7.62
Maior valor: 10
Menor valor: 5
Acima da média: 8, 10
```

### `multiplicacao_matrizes.py`

Cada linha da matriz é digitada com os valores separados por espaço.

```
Dimensões da matriz A
 Linhas (m): 2
 Colunas (n): 3
Dimensões da matriz B
 Linhas: 3
 Colunas (p): 2
Matriz A (2x3), uma linha por vez:
 Linha 1: 1 2 3
 Linha 2: 4 5 6
Matriz B (3x2), uma linha por vez:
 Linha 1: 7 8
 Linha 2: 9 10
 Linha 3: 11 12

Matriz A:
 [ 1 2 3 ]
 [ 4 5 6 ]
Matriz B:
 [  7  8 ]
 [  9 10 ]
 [ 11 12 ]
Matriz C = A x B:
 [  58  64 ]
 [ 139 154 ]
```

Se o número de colunas de A for diferente do número de linhas de B, o programa
avisa e encerra sem pedir os valores:

```
Erro: A tem 3 coluna(s) e B tem 2 linha(s). Para multiplicar, esses números precisam ser iguais.
```

### `cadastro_alunos.py`

```
Quantos alunos? 3
Aluno 1
 Nome: Ana Souza
 Matrícula: 0042
 Nota: 7,5
Aluno 2
 Nome: Bruno Lima
 Matrícula: 0007
 Nota: 5
Aluno 3
 Nome: Carla Dias
 Matrícula: 0013
 Nota: 6

3 aluno(s) gravado(s) em alunos.txt.

Alunos com nota igual ou superior a 6.0:
 0042 - Ana Souza: 7.5
 0013 - Carla Dias: 6.0
```

O arquivo `alunos.txt` gerado tem um aluno por linha, no formato
`nome;matrícula;nota`:

```
Ana Souza;0042;7.5
Bruno Lima;0007;5.0
Carla Dias;0013;6.0
```

Observações:

- O caractere `;` não pode ser usado nos campos de texto, pois é o separador do arquivo.
- A matrícula é guardada como texto para preservar zeros à esquerda (`0042`).
- A nota deve estar entre 0 e 10.
- O arquivo é recriado a cada execução, então os dados anteriores são sobrescritos.

## Validação de entrada

Os três programas repetem a pergunta até receber um valor válido:

- quantidades e dimensões devem ser inteiros maiores que zero;
- números reais aceitam ponto ou vírgula (`7.5` ou `7,5`);
- cada linha de matriz deve ter exatamente a quantidade de valores esperada.

