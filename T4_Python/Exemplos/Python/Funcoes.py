total = 100


def saudacao(nome):
    print("Ola,", nome)


def soma(x, y):
    return x + y


def maior(a, b):
    if a > b:
        return a
    else:
        return b


def tentar_alterar(n):
    n = n * 2
    print("Dentro: n =", n)


def dobrar_elementos(v):
    for i in range(len(v)):
        v[i] = v[i] * 2


def trocar_referencia(v):
    v = [99, 99, 99]
    print("Dentro: v =", v)


def escopo_local():
    total = 5
    print("Local: total =", total)


def escopo_global():
    global total
    total += 1
    print("Global alterada: total =", total)


print("--- Procedimento e funcao ---")
saudacao("Ana")
print("soma(3, 4) =", soma(3, 4))
print("maior(8, 5) =", maior(8, 5))

print("\n--- Parametro por valor (int) ---")
x = 10
print("Antes: x =", x)
tentar_alterar(x)
print("Depois: x =", x)

print("\n--- Parametro por referencia (lista) ---")
numeros = [1, 2, 3]
print("Antes:", numeros)
dobrar_elementos(numeros)
print("Depois de dobrar:", numeros)
trocar_referencia(numeros)
print("Depois de trocar:", numeros)

print("\n--- Escopo de variaveis ---")
print("Global antes: total =", total)
escopo_local()
print("Global depois do local: total =", total)
escopo_global()
print("Global no final: total =", total)