"""06 - Estruturas de repetição: teste no início, teste no final e contador.

Python tem while e for. Não tem do-while: o laço com teste no final é feito
com while True e break.

Como executar:  python3 06-repeticao.py
"""

# --- Teste no início: while ----------------------------------------------------
i = 1
while i <= 3:
    print("while:", i)
    i += 1

# --- Com contador: for com range(início, fim exclusivo, passo) ---------------
for i in range(0, 10, 3):
    print("for com range:", i)

for i in range(3, 0, -1):            # contagem regressiva
    print("regressivo:", i)

# --- O for do Python percorre os elementos diretamente (como o for-each) ------
for linguagem in ["Java", "Python"]:
    print("para cada:", linguagem)

# --- Teste no final (equivalente ao do-while) --------------------------------
# O corpo executa pelo menos uma vez, e o teste fica no fim, com break.
# Aqui as "digitações" vêm de uma lista, para o exemplo rodar sozinho. Num
# programa real, a linha seria:  valor = int(input("Valor: "))
digitados = iter([-3, -1, 5])
while True:
    valor = next(digitados)
    print("do-while: leu", valor)
    if valor >= 0:                   # condição de saída, testada no final
        break

# --- break e continue -----------------------------------------------------------
for n in range(1, 8):
    if n % 2 == 0:
        continue                     # pula os pares
    if n > 5:
        break                        # encerra o laço
    print("ímpar até 5:", n)

# --- for com else: o else roda quando o laço termina SEM break ---------------
for n in [3, 5, 7]:
    if n % 2 == 0:
        print("achou um par")
        break
else:
    print("for-else: nenhum par encontrado")


# Saída:
# while: 1
# while: 2
# while: 3
# for com range: 0
# for com range: 3
# for com range: 6
# for com range: 9
# regressivo: 3
# regressivo: 2
# regressivo: 1
# para cada: Java
# para cada: Python
# do-while: leu -3
# do-while: leu -1
# do-while: leu 5
# ímpar até 5: 1
# ímpar até 5: 3
# ímpar até 5: 5
# for-else: nenhum par encontrado
#
# Equivalente em Java:
# while (i <= 3) { ...; i++; }
# for (int i = 0; i < 10; i += 3) { ... }
# for (String linguagem : linguagens) { ... }
# do { valor = entrada.nextInt(); } while (valor < 0);
