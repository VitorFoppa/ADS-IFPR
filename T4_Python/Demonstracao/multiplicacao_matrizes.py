def ler_matriz(nome, linhas, colunas):
    matriz = []
    for i in range(linhas):
        linha = []
        for j in range(colunas):
            valor = float(input(nome + "[" + str(i) + "][" + str(j) + "]: "))
            linha.append(valor)
        matriz.append(linha)
    return matriz


def mostrar(nome, matriz):
    print(nome + ":")
    for linha in matriz:
        for valor in linha:
            print(f"{valor:8.2f}", end="")
        print()


m = int(input("Linhas de A: "))
n = int(input("Colunas de A: "))
q = int(input("Linhas de B: "))
p = int(input("Colunas de B: "))

if n != q:
    print("\nErro: multiplicacao impossivel.")
    print("A tem", n, "colunas e B tem", q, "linhas (devem ser iguais).")
else:
    A = ler_matriz("A", m, n)
    B = ler_matriz("B", n, p)

    C = [[0.0] * p for _ in range(m)]
    for i in range(m):
        for j in range(p):
            for k in range(n):
                C[i][j] += A[i][k] * B[k][j]

    print()
    mostrar("A", A)
    mostrar("B", B)
    mostrar("C = A x B", C)