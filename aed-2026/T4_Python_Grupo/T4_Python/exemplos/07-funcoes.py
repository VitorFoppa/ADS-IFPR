"""07 - Funções e procedimentos: declaração, retorno, parâmetros e escopo.

Funções são declaradas com def. Não se declara tipo de retorno: uma função
sem return devolve None (é o "procedimento", o void do Java).

Como executar:  python3 07-funcoes.py
"""


# --- Função com retorno e parâmetro com valor padrão --------------------------
def soma(a, b=0):
    return a + b


print("soma(3) =", soma(3), "| soma(3, 4) =", soma(3, 4))
print("argumentos por nome: soma(b=1, a=2) =", soma(b=1, a=2))


# --- Mais de um valor de retorno (na verdade, uma tupla) ---------------------
def divisao(a, b):
    return a // b, a % b


quociente, resto = divisao(9, 2)
print("divisao(9, 2): quociente", quociente, "e resto", resto)


# --- Procedimento: não devolve nada (devolve None) ---------------------------
def saudar(nome):
    print(f"Olá, {nome}!")


resultado = saudar("Ana")
print("O procedimento devolveu:", resultado)


# --- Passagem de parâmetros --------------------------------------------------
# Python não tem "por valor" e "por referência" explícitos: a função recebe
# uma referência ao objeto, como os objetos e vetores em Java.
# - Objetos IMUTÁVEIS (int, float, str, tupla) não podem ser alterados dentro
#   da função: o efeito é o de passagem por valor.
# - Objetos MUTÁVEIS (lista, dicionário) podem ser alterados, e a alteração
#   aparece fora: o efeito é o de passagem por referência.
def altera(numero, lista):
    numero = 99            # só muda a variável local
    lista.append(99)       # altera a lista original


n = 1
valores = [1, 2]
altera(n, valores)
print("Depois de altera(): n =", n, "e valores =", valores)


# --- Escopo de variáveis ------------------------------------------------------
total = 0                  # variável global (do módulo)


def incrementa():
    global total           # sem esta linha, total seria uma nova variável local
    total += 1


def local():
    total = 100            # variável local, com o mesmo nome da global
    return total


incrementa()
incrementa()
print("global total =", total, "| local() devolve", local(), "| global continua", total)


# --- Funções são valores: podem ser passadas como parâmetro -------------------
def aplicar(funcao, valor):
    return funcao(valor)


print("aplicar(abs, -5) =", aplicar(abs, -5))
print("lambda (função anônima):", aplicar(lambda x: x * 2, 21))


# Saída:
# soma(3) = 3 | soma(3, 4) = 7
# argumentos por nome: soma(b=1, a=2) = 3
# divisao(9, 2): quociente 4 e resto 1
# Olá, Ana!
# O procedimento devolveu: None
# Depois de altera(): n = 1 e valores = [1, 2, 99]
# global total = 2 | local() devolve 100 | global continua 2
# aplicar(abs, -5) = 5
# lambda (função anônima): 42
#
# Equivalente em Java:
# public static int soma(int a, int b) { return a + b; }
# public static int soma(int a) { return soma(a, 0); }   // sobrecarga no lugar do valor padrão
# public static void saudar(String nome) { ... }         // void = procedimento
