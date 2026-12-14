"""09 - Vetores: declaração, inicialização, acesso, percurso e tamanho.

Python não tem vetor de tamanho fixo no núcleo da linguagem. O equivalente é
a LISTA, que tem tamanho dinâmico (cresce e diminui) e aceita tipos misturados.

Como executar:  python3 09-vetores.py
"""

# --- Declaração e inicialização --------------------------------------------------
notas = [7.5, 4.0, 9.5, 6.0]          # com valores
zeros = [0] * 5                       # cinco zeros
vazia = []                            # vazia
quadrados = [i * i for i in range(1, 6)]   # compreensão de lista
print("notas:", notas, "| zeros:", zeros, "| vazia:", vazia, "| quadrados:", quadrados)

# --- Acesso por índice (começa em 0) ---------------------------------------------
print("primeiro:", notas[0], "| último:", notas[-1])
notas[1] = 5.0                        # alteração
print("depois de alterar notas[1]:", notas)

# --- Tamanho ------------------------------------------------------------------------
print("tamanho:", len(notas))

# --- Tamanho dinâmico ---------------------------------------------------------------
notas.append(8.0)                     # acrescenta no fim
notas.insert(0, 10.0)                 # insere na posição 0
removido = notas.pop()                # remove e devolve o último
print("depois de append/insert/pop:", notas, "| removido:", removido)

# --- Percurso -----------------------------------------------------------------------
for nota in notas:                    # só os valores
    print("valor:", nota)

for i, nota in enumerate(notas):      # índice e valor juntos
    print(f"notas[{i}] = {nota}")

for i in range(len(notas)):           # pelo índice, como em Java
    notas[i] = notas[i] + 0.5
print("todas +0.5:", notas)

# --- Operações úteis ------------------------------------------------------------------
print("soma:", sum(notas), "| maior:", max(notas), "| menor:", min(notas))
print("ordenada (nova lista):", sorted(notas))
print("9.5 está na lista?", 9.5 in notas)
print("fatia notas[1:3]:", notas[1:3])

# --- Filtrar com compreensão de lista -----------------------------------------------
# Em Java, com vetor de tamanho fixo, seriam duas passagens (contar e preencher).
aprovadas = [nota for nota in notas if nota >= 6]
print("aprovadas:", aprovadas)

# --- Tipos misturados (possível, mas use com moderação) ------------------------------
print("misturada:", [1, "dois", 3.0, True])


# Saída:
# notas: [7.5, 4.0, 9.5, 6.0] | zeros: [0, 0, 0, 0, 0] | vazia: [] | quadrados: [1, 4, 9, 16, 25]
# primeiro: 7.5 | último: 6.0
# depois de alterar notas[1]: [7.5, 5.0, 9.5, 6.0]
# tamanho: 4
# depois de append/insert/pop: [10.0, 7.5, 5.0, 9.5, 6.0] | removido: 8.0
# valor: 10.0
# valor: 7.5
# valor: 5.0
# valor: 9.5
# valor: 6.0
# notas[0] = 10.0
# notas[1] = 7.5
# notas[2] = 5.0
# notas[3] = 9.5
# notas[4] = 6.0
# todas +0.5: [10.5, 8.0, 5.5, 10.0, 6.5]
# soma: 40.5 | maior: 10.5 | menor: 5.5
# ordenada (nova lista): [5.5, 6.5, 8.0, 10.0, 10.5]
# 9.5 está na lista? False
# fatia notas[1:3]: [8.0, 5.5]
# aprovadas: [10.5, 8.0, 10.0, 6.5]
# misturada: [1, 'dois', 3.0, True]
#
# Equivalente em Java:
# double[] notas = {7.5, 4.0, 9.5, 6.0};   // tamanho fixo
# int[] zeros = new int[5];
# notas.length                            // em Python, len(notas)
# for (double nota : notas) { ... }
# // Para tamanho dinâmico: ArrayList<Double> lista = new ArrayList<>();
