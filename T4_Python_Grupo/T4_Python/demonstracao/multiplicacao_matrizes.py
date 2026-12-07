"""Multiplicação de matrizes.

Lê duas matrizes A (m x n) e B (n x p) e mostra a matriz produto C = A x B.
Se o número de colunas de A for diferente do número de linhas de B, a
multiplicação não é definida, e o programa mostra uma mensagem de erro.
"""


def ler_inteiro_positivo(mensagem):
    """Lê um número inteiro maior que zero, repetindo até a entrada ser válida."""
    while True:                       # Python não tem do-while
        try:
            valor = int(input(mensagem))
        except ValueError:
            print("Digite um número inteiro.")
            continue
        if valor > 0:
            return valor
        print("O número deve ser maior que zero.")


def ler_matriz(nome, linhas, colunas):
    """Lê uma matriz digitada linha por linha, com os valores separados por espaço."""
    print(f"Matriz {nome} ({linhas}x{colunas}), uma linha por vez:")
    matriz = []                       # a matriz é uma lista de listas
    for i in range(linhas):
        while True:
            # split() quebra o texto nos espaços: "1 2 3" vira ["1", "2", "3"]
            partes = input(f"  Linha {i + 1}: ").split()
            if len(partes) != colunas:
                print(f"  Digite exatamente {colunas} número(s).")
                continue
            try:
                # Compreensão de lista: converte cada pedaço de texto em número.
                # replace() permite digitar com vírgula decimal (2,5).
                linha = [float(parte.replace(",", ".")) for parte in partes]
            except ValueError:
                print("  Use apenas números.")
                continue
            matriz.append(linha)      # acrescenta a linha inteira na matriz
            break
    return matriz


def multiplicar(a, b):
    """Devolve a matriz A x B, ou None se as dimensões forem incompatíveis."""
    m = len(a)                        # linhas de A
    n = len(a[0])                     # colunas de A
    if n != len(b):                   # colunas de A precisam ser iguais às linhas de B
        return None                   # None é o equivalente ao null do Java
    p = len(b[0])                     # colunas de B

    # Cria uma matriz m x p cheia de zeros. Atenção: [[0.0] * p] * m pareceria
    # funcionar, mas repetiria a MESMA linha m vezes (todas apontando para a
    # mesma lista). A forma abaixo cria uma linha nova a cada repetição.
    c = [[0.0] * p for _ in range(m)]   # "_" indica uma variável que não será usada

    for i in range(m):
        for j in range(p):
            for k in range(n):        # soma dos produtos: linha i de A, coluna j de B
                c[i][j] += a[i][k] * b[k][j]
    return c


def imprimir_matriz(nome, matriz):
    """Mostra a matriz com as colunas alinhadas à direita."""
    # Descobre o texto mais largo para alinhar todas as colunas.
    largura = max(len(f"{valor:g}") for linha in matriz for valor in linha)
    print(f"Matriz {nome}:")
    for linha in matriz:
        # {valor:>{largura}g}: alinha à direita (>) ocupando "largura" caracteres
        print("  [ " + "  ".join(f"{valor:>{largura}g}" for valor in linha) + " ]")


def main():
    print("Dimensões da matriz A")
    m = ler_inteiro_positivo("  Linhas (m): ")
    n = ler_inteiro_positivo("  Colunas (n): ")
    print("Dimensões da matriz B")
    linhas_b = ler_inteiro_positivo("  Linhas: ")
    p = ler_inteiro_positivo("  Colunas (p): ")

    # Cláusula de guarda: verifica o erro logo no início e encerra a função.
    if n != linhas_b:
        print(f"\nErro: A tem {n} coluna(s) e B tem {linhas_b} linha(s). "
              "Para multiplicar, esses números precisam ser iguais.")
        return                        # sai de main(), como o return do Java

    a = ler_matriz("A", m, n)
    b = ler_matriz("B", linhas_b, p)
    c = multiplicar(a, b)

    print()
    imprimir_matriz("A", a)
    imprimir_matriz("B", b)
    imprimir_matriz("C = A x B", c)


if __name__ == "__main__":
    main()
