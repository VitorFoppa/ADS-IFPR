# Seminário de linguagens de programação: Python

Disciplina de Algoritmos e Estruturas de Dados  
Tecnologia em Análise e Desenvolvimento de Sistemas, IFPR, Campus Cascavel, 2026

## Integrantes

- Felipe Moraes
- Frederico Nobre
- Jeferson Brito
- Vitor Foppa

## Conteúdo

```
T4_Python/
├── slides.pdf             # apresentação
├── README.md              # este arquivo
├── ordenacao              # exemplos de algoritmos de ordenação
│   └── ordenacao_benckmark.py
├── numeros.txt            # 10000 numeros aleatorios
├── resultados.txt         # resultados da execução dos algoritmos
├── Dockerfile             # imagem docker
├── .dockerignore          # ignore docker
├── exemplos/              # 13 exemplos das estruturas básicas da linguagem
│   ├── 01-ola_mundo.py
│   ├── 02-variaveis.py
│   ├── 03-entrada_saida.py
│   ├── 04-operadores.py
│   ├── 05-selecao.py
│   ├── 06-repeticao.py
│   ├── 07-funcoes.py
│   ├── 08-strings.py
│   ├── 09-vetores.py
│   ├── 10-matrizes.py
│   ├── 11-registros.py
│   ├── 12-arquivos.py
│   └── 13-erros.py
└── programas/             # programas de demonstração
    ├── media_vetor.py
    ├── multiplicacao_matrizes.py
    └── cadastro_alunos.py
```

Cada exemplo começa com uma explicação do tema e termina com a saída obtida
e a forma equivalente em Java, em comentários.

## Requisitos

- Python 3.10 ou mais recente (o exemplo `05-selecao.py` usa `match`, que surgiu
  no 3.10). Testado com o Python 3.13 e o 3.15.
- Nenhuma biblioteca externa: tudo vem da biblioteca padrão.

Para conferir a versão instalada:

```
python3 --version      # macOS e Linux
py --version           # Windows
```

## Como executar

Python não tem etapa de compilação separada: o mesmo comando compila e executa.

```
cd exemplos
python3 01-ola_mundo.py
```

No Windows, troque `python3` por `py`.

Observações:

- `03-entrada_saida.py` pede um nome, uma idade e uma altura pelo teclado.
- `12-arquivos.py` cria o arquivo `exemplo_arquivo.txt` na pasta atual.

Os programas de demonstração rodam da mesma forma:

```
cd programas
python3 media_vetor.py
python3 multiplicacao_matrizes.py
python3 cadastro_alunos.py
```

| Programa | O que faz | O que demonstra |
|---|---|---|
| `media_vetor.py` | Lê N números reais e mostra a média, o maior, o menor e os valores acima da média | listas, funções, validação da entrada com `try`/`except` |
| `multiplicacao_matrizes.py` | Lê duas matrizes e mostra o produto, ou avisa se as dimensões não permitem a multiplicação | lista de listas, laço triplo, retorno `None` |
| `cadastro_alunos.py` | Cadastra alunos, grava em `alunos.txt`, lê o arquivo de volta e lista quem tem nota a partir de 6,0 | `dataclass` como registro, arquivos com `with open`, compreensão de lista |

Os programas aceitam vírgula ou ponto como separador decimal (`7,5` ou `7.5`).


 

## Execução com Docker

Execute o comando:

```bash
docker build -t demonstracao-python .
```

Esse comando realiza as seguintes operações:

- Baixa a imagem base do Python 3.12, caso necessário.
- Cria o ambiente de execução.
- Copia os arquivos Python para dentro da imagem.
- Prepara o ambiente para executar os programas.

**Observação:** a construção da imagem é realizada apenas na primeira execução ou quando houver alterações que exijam reconstrução.

### Executar a demonstração

Após a construção da imagem, execute:

```bash
docker run --rm -it demonstracao-python
```

Será apresentado um menu interativo:

```text
================================
       DEMONSTRAÇÃO PYTHON
================================
1 - Cadastro de alunos
2 - Média de um vetor
3 - Multiplicação de matrizes
0 - Sair
================================

Escolha uma opção:
```

Digite o número correspondente ao programa que deseja executar.

### Encerrar a execução

Para finalizar a demonstração, selecione a opção `0`.

## Informações importantes

- Não é necessário instalar Python no computador.
- A primeira construção da imagem requer conexão com a internet.
- Após a construção, os programas podem ser executados sem conexão com a internet.
- Cada execução cria um novo container, que é removido automaticamente ao finalizar.

## Fontes

Documentação oficial do Python (docs.python.org e peps.python.org) e Wikipedia.
A lista completa está no último slide antes do encerramento.
