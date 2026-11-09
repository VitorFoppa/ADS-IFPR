class SaldoInsuficiente(Exception):
    pass


def dividir(a, b):
    return a // b


def dividir_codigo(a, b):
    if b == 0:
        return -1
    return a // b


def sacar(saldo, valor):
    if valor > saldo:
        raise SaldoInsuficiente("saldo insuficiente")
    return saldo - valor


print("--- Sem tratamento (o programa pararia) ---")
print("dividir(10, 2) =", dividir(10, 2))
print("dividir(10, 0) geraria um erro e o programa terminaria")

print("\n--- try / except ---")
try:
    print("resultado =", dividir(10, 0))
except ZeroDivisionError:
    print("erro: divisao por zero")
print("o programa continua")

print("\n--- Conversao de texto para numero ---")
try:
    n = int("abc")
    print("n =", n)
except ValueError:
    print("erro: texto invalido para inteiro")

print("\n--- Indice fora dos limites ---")
v = [1, 2, 3]
try:
    print(v[5])
except IndexError:
    print("erro: indice fora dos limites")

print("\n--- Varios tipos de erro ---")
entradas = ["10", "0", "x"]
for e in entradas:
    try:
        r = 100 // int(e)
        print("100 /", e, "=", r)
    except ZeroDivisionError:
        print("erro com", e, ": divisao por zero")
    except ValueError:
        print("erro com", e, ": nao e numero")

print("\n--- finally ---")
try:
    print("tentando")
    x = 1 // 0
except ZeroDivisionError:
    print("erro capturado")
finally:
    print("finally sempre executa")

print("\n--- else (sem erro) ---")
try:
    r = dividir(8, 2)
except ZeroDivisionError:
    print("erro")
else:
    print("sem erros, r =", r)

print("\n--- Lancando um erro (raise / throw) ---")
try:
    saldo = sacar(100, 30)
    print("saldo apos saque =", saldo)
    saldo = sacar(saldo, 500)
    print("saldo apos saque =", saldo)
except SaldoInsuficiente as e:
    print("erro:", e)

print("\n--- Codigo de retorno ---")
for b in [2, 0]:
    r = dividir_codigo(10, b)
    if r == -1:
        print("10 /", b, "= falhou (codigo -1)")
    else:
        print("10 /", b, "=", r)