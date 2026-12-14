"""02 - Variáveis e constantes: declaração, atribuição, tipos e nomenclatura.

Em Python, a variável é criada na primeira atribuição, sem declarar o tipo.
Quem tem tipo é o valor (tipagem dinâmica), e o Python não converte tipos
sozinho em operações incompatíveis (tipagem forte).

Como executar:  python3 02-variaveis.py
"""

# --- Declaração e atribuição: basta atribuir --------------------------------
nome = "Ana"            # str: texto
idade = 20              # int: inteiro, sem limite de tamanho
altura = 1.68           # float: real (equivale ao double do Java)
aprovada = True         # bool: True ou False, com maiúscula
apelido = None          # None: ausência de valor (o null do Java)

print("Tipos:", type(nome), type(idade), type(altura), type(aprovada), type(apelido))

# --- Tipagem dinâmica: a mesma variável pode receber outro tipo -------------
idade = "vinte"
print("Agora idade é:", type(idade))

# --- Inteiros sem limite: não há estouro como no int/long do Java -----------
print("2 elevado a 100 =", 2 ** 100)

# --- Atribuição múltipla e troca de valores sem variável temporária ---------
a, b = 1, 2
a, b = b, a
print("Depois da troca: a =", a, "e b =", b)

# --- Conversão explícita entre tipos ----------------------------------------
print(int("42") + 1, float("2.5") * 2, str(10) + "0")

# --- Não existe tipo char: um caractere é uma string de tamanho 1 ----------
letra = "A"
print("Tipo de 'A':", type(letra), "| código:", ord(letra), "| de volta:", chr(66))

# --- Constantes: Python não tem "final" --------------------------------------
# Por convenção, nomes em MAIÚSCULAS indicam constantes. Nada impede a
# alteração, mas ninguém deve alterá-las.
VALOR_MAXIMO = 255
PI = 3.14159
print("Constantes por convenção:", VALOR_MAXIMO, PI)

# --- Regras de nomenclatura (guia de estilo PEP 8) --------------------------
# variáveis e funções: snake_case       -> valor_inteiro, ler_nota()
# classes:             CamelCase        -> AlunoRegular
# constantes:          MAIÚSCULAS       -> VALOR_MAXIMO
# Nomes diferenciam maiúsculas de minúsculas, não começam com número e não
# podem ser palavras reservadas (if, for, class, def...).
valor_inteiro = 10
Valor_Inteiro = 20      # é outra variável
print("Maiúsculas importam:", valor_inteiro, Valor_Inteiro)


# Saída:
# Tipos: <class 'str'> <class 'int'> <class 'float'> <class 'bool'> <class 'NoneType'>
# Agora idade é: <class 'str'>
# 2 elevado a 100 = 1267650600228229401496703205376
# Depois da troca: a = 2 e b = 1
# 43 5.0 100
# Tipo de 'A': <class 'str'> | código: 65 | de volta: B
# Constantes por convenção: 255 3.14159
# Maiúsculas importam: 10 20
#
# Equivalente em Java:
# String nome = "Ana";
# int idade = 20;
# double altura = 1.68;
# boolean aprovada = true;
# char letra = 'A';
# final int VALOR_MAXIMO = 255;   // constante de verdade
# idade = "vinte";                 // erro de compilação
