"""10 - Matrizes: declaração, inicialização, acesso e percurso.

Uma matriz é uma lista de listas: cada elemento da lista externa é uma linha.

Como executar:  python3 10-matrizes.py
"""

# --- Declaração com valores ---------------------------------------------------------
m = [
    [1, 2, 3],
    [4, 5, 6],
]
print("matriz:", m)
print("linhas:", len(m), "| colunas:", len(m[0]))

# --- Acesso e alteração: m[linha][coluna] -----------------------------------------
print("m[1][2] =", m[1][2])
m[0][0] = 10
print("depois de m[0][0] = 10:", m)

# --- Inicialização com zeros (3 linhas x 4 colunas) ---------------------------------
zeros = [[0] * 4 for _ in range(3)]     # "_" é uma variável que não será usada
zeros[1][2] = 7
print("zeros:", zeros)

# ATENÇÃO: [[0] * 4] * 3 parece igual, mas repete a MESMA linha 3 vezes.
errada = [[0] * 4] * 3
errada[1][2] = 7
print("forma errada:", errada)          # o 7 aparece nas três linhas

# --- Percurso pelos índices, como em Java ---------------------------------------------
for i in range(len(m)):
    for j in range(len(m[i])):
        print(f"m[{i}][{j}] = {m[i][j]}")

# --- Percurso direto pelos elementos ---------------------------------------------------
print("impressão em formato de tabela:")
for linha in m:
    print("  ".join(f"{valor:3d}" for valor in linha))

# --- Soma de cada linha ------------------------------------------------------------------
for i, linha in enumerate(m):
    print(f"soma da linha {i}: {sum(linha)}")

# --- Transposta: com laços e com zip -----------------------------------------------------
transposta = [[m[i][j] for i in range(len(m))] for j in range(len(m[0]))]
print("transposta com laços:", transposta)
print("transposta com zip:  ", [list(coluna) for coluna in zip(*m)])


# Saída:
# matriz: [[1, 2, 3], [4, 5, 6]]
# linhas: 2 | colunas: 3
# m[1][2] = 6
# depois de m[0][0] = 10: [[10, 2, 3], [4, 5, 6]]
# zeros: [[0, 0, 0, 0], [0, 0, 7, 0], [0, 0, 0, 0]]
# forma errada: [[0, 0, 7, 0], [0, 0, 7, 0], [0, 0, 7, 0]]
# m[0][0] = 10
# m[0][1] = 2
# m[0][2] = 3
# m[1][0] = 4
# m[1][1] = 5
# m[1][2] = 6
# impressão em formato de tabela:
#  10    2    3
#   4    5    6
# soma da linha 0: 15
# soma da linha 1: 15
# transposta com laços: [[10, 4], [2, 5], [3, 6]]
# transposta com zip:   [[10, 4], [2, 5], [3, 6]]
#
# Equivalente em Java:
# int[][] m = { {1, 2, 3}, {4, 5, 6} };
# int[][] zeros = new int[3][4];
# for (int i = 0; i < m.length; i++)
#     for (int j = 0; j < m[i].length; j++)
#         System.out.println(m[i][j]);
