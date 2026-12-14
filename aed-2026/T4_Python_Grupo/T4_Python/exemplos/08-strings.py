"""08 - Cadeias de caracteres (strings): declaração, concatenação, comparação e operações.

Strings são imutáveis, como em Java. Aspas simples e duplas são equivalentes.

Como executar:  python3 08-strings.py
"""

# --- Declaração ----------------------------------------------------------------
s = "Python"
outra = 'aspas simples também valem'
varias_linhas = """Texto
em duas linhas"""
print(s, "|", outra, "|", varias_linhas.replace("\n", " / "))

# --- Concatenação e repetição --------------------------------------------------
print("Concatenação:", s + " e Java")
print("Repetição:", "ab" * 3)
print("Número precisa virar texto:", "Versão " + str(3))   # "Versão " + 3 dá erro

# --- Tamanho, índices e fatiamento ----------------------------------------------
print("len:", len(s))
print("s[0]:", s[0], "| s[-1]:", s[-1])         # índice negativo conta do fim
print("s[0:3]:", s[0:3], "| s[::-1]:", s[::-1]) # fatia e string invertida

# --- Comparação: == compara o CONTEÚDO (o papel do .equals do Java) ----------
print("'ana' == 'ana':", "ana" == "ana")
print("'ana' < 'bia':", "ana" < "bia")          # ordem alfabética (pelos códigos)

# --- Principais operações (métodos) --------------------------------------------
frase = "  Aprender Python depois de Java  "
print("strip:", f"[{frase.strip()}]")
print("upper:", s.upper(), "| lower:", s.lower())
print("replace:", s.replace("P", "J"))
print("split:", "maçã,banana,uva".split(","))
print("join:", "-".join(["a", "b", "c"]))
print("find:", s.find("th"), "| count:", "banana".count("a"))
print("startswith:", s.startswith("Py"), "| in:", "tho" in s)
print("isdigit:", "123".isdigit(), "| isupper:", "ABC".isupper())

# --- Percorrer os caracteres ---------------------------------------------------
for letra in "Oi!":
    print("caractere:", letra)

# --- Imutabilidade: não dá para trocar um caractere ----------------------------
try:
    s[0] = "J"
except TypeError as erro:
    print("Erro ao alterar:", erro)


# Saída:
# Python | aspas simples também valem | Texto / em duas linhas
# Concatenação: Python e Java
# Repetição: ababab
# Número precisa virar texto: Versão 3
# len: 6
# s[0]: P | s[-1]: n
# s[0:3]: Pyt | s[::-1]: nohtyP
# 'ana' == 'ana': True
# 'ana' < 'bia': True
# strip: [Aprender Python depois de Java]
# upper: PYTHON | lower: python
# replace: Jython
# split: ['maçã', 'banana', 'uva']
# join: a-b-c
# find: 2 | count: 3
# startswith: True | in: True
# isdigit: True | isupper: True
# caractere: O
# caractere: i
# caractere: !
# Erro ao alterar: 'str' object does not support item assignment
#
# Equivalente em Java:
# s.length()          -> len(s)
# s.charAt(0)         -> s[0]
# s.substring(0, 3)   -> s[0:3]
# s.equals("Python")  -> s == "Python"
# s.compareTo("bia")  -> s < "bia"
