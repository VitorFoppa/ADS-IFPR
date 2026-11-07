m = [[1, 2, 3], [4, 5, 6], [7, 8, 9]]
zeros = [[0] * 4 for _ in range(2)]

print("--- Declaracao e inicializacao ---")
print("m =", m)
print("zeros =", zeros)

print("\n--- Tamanho ---")
print("linhas de m =", len(m))
print("colunas de m =", len(m[0]))
print("zeros:", len(zeros), "linhas e", len(zeros[0]), "colunas")

print("\n--- Acesso por indices ---")
print("m[0][0] =", m[0][0])
print("m[1][2] =", m[1][2])
print("ultimo =", m[len(m) - 1][len(m[0]) - 1])
m[1][1] = 50
print("apos m[1][1] = 50:", m)

print("\n--- Percurso por linhas e colunas ---")
for i in range(len(m)):
    for j in range(len(m[i])):
        print(f"{m[i][j]:3d}", end="")
    print()

print("\n--- Percurso direto (for each) ---")
soma = 0
for linha in m:
    for valor in linha:
        soma += valor
print("soma de todos =", soma)

print("\n--- Soma por linha ---")
for i in range(len(m)):
    s = 0
    for j in range(len(m[i])):
        s += m[i][j]
    print("linha", i, "=", s)

print("\n--- Soma por coluna ---")
for j in range(len(m[0])):
    s = 0
    for i in range(len(m)):
        s += m[i][j]
    print("coluna", j, "=", s)

print("\n--- Diagonal principal ---")
diagonal = 0
for i in range(len(m)):
    diagonal += m[i][i]
print("soma da diagonal =", diagonal)

print("\n--- Transposta ---")
t = [[0] * 3 for _ in range(3)]
for i in range(3):
    for j in range(3):
        t[j][i] = m[i][j]
print("t =", t)

print("\n--- Matriz irregular ---")
irregular = [[1], [2, 3], [4, 5, 6]]
for i in range(len(irregular)):
    print("linha", i, "tem", len(irregular[i]), "elementos")
print("irregular =", irregular)