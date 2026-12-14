"""04 - Operadores: aritméticos, relacionais, lógicos e de atribuição; precedência.

Como executar:  python3 04-operadores.py
"""

# --- Aritméticos -------------------------------------------------------------
print("7 / 2  =", 7 / 2)      # divisão real: sempre dá float
print("7 // 2 =", 7 // 2)     # divisão inteira (arredonda para baixo)
print("7 % 2  =", 7 % 2)      # resto
print("2 ** 3 =", 2 ** 3)     # potência (em Java: Math.pow)

# Com negativos, // arredonda para baixo e o resto acompanha o sinal do divisor.
print("-7 // 2 =", -7 // 2, "e -7 % 2 =", -7 % 2)   # em Java: -3 e -1

# --- Relacionais: o resultado é True ou False --------------------------------
x = 5
print("x == 5:", x == 5, "| x != 5:", x != 5, "| x >= 3:", x >= 3)
print("1 < x < 10:", 1 < x < 10)          # comparação encadeada

# --- Lógicos: são palavras (and, or, not) ------------------------------------
tem_nota = True
tem_frequencia = False
print("and:", tem_nota and tem_frequencia, "| or:", tem_nota or tem_frequencia,
      "| not:", not tem_nota)

# --- Atribuição composta -------------------------------------------------------
contador = 10
contador += 5       # 15
contador -= 3       # 12
contador *= 2       # 24
contador //= 5      # 4
print("contador =", contador)
# Não existe ++ nem --: x++ é erro de sintaxe; use x += 1.

# --- Pertinência e identidade -------------------------------------------------
print("'th' in 'Python':", "th" in "Python")   # in: está contido?
lista1 = [1, 2]
lista2 = [1, 2]
print("== compara conteúdo:", lista1 == lista2, "| is compara o objeto:", lista1 is lista2)

# --- Precedência (da maior para a menor) --------------------------------------
# **  ->  -x  ->  * / // %  ->  + -  ->  comparações  ->  not  ->  and  ->  or
print("2 + 3 * 4 =", 2 + 3 * 4)            # 14: multiplicação primeiro
print("(2 + 3) * 4 =", (2 + 3) * 4)        # 20: parênteses mudam a ordem
print("-2 ** 2 =", -2 ** 2)                # -4: potência antes do sinal
print("True or False and False =", True or False and False)   # and antes de or


# Saída:
# 7 / 2  = 3.5
# 7 // 2 = 3
# 7 % 2  = 1
# 2 ** 3 = 8
# -7 // 2 = -4 e -7 % 2 = 1
# x == 5: True | x != 5: False | x >= 3: True
# 1 < x < 10: True
# and: False | or: True | not: False
# contador = 4
# 'th' in 'Python': True
# == compara conteúdo: True | is compara o objeto: False
# 2 + 3 * 4 = 14
# (2 + 3) * 4 = 20
# -2 ** 2 = -4
# True or False and False = True
#
# Equivalente em Java:
# 7 / 2            // 3 (inteiros): em Python, 7 // 2
# Math.pow(2, 3)   // em Python, 2 ** 3
# a && b, a || b, !a    // em Python, and, or, not
# x++              // em Python, x += 1
