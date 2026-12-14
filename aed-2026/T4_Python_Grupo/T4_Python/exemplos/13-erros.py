"""13 - Tratamento de erros: exceções.

Python usa exceções, com try, except (o catch do Java), else e finally.
raise lança uma exceção (o throw do Java).

Diferença importante: Python NÃO tem exceções verificadas (checked). Não
existe "throws": nada obriga a tratar uma exceção. É como se todas fossem
RuntimeException.

Como executar:  python3 13-erros.py
"""


# --- try / except / else / finally --------------------------------------------------
def converter(texto):
    try:
        numero = int(texto)
    except ValueError:                    # texto que não é número
        print(f"  '{texto}' não é um inteiro")
        return None
    else:                                 # só roda se NÃO houve exceção
        print(f"  '{texto}' convertido com sucesso")
        return numero
    finally:                              # roda sempre, com ou sem exceção
        print("  (fim da tentativa)")


for entrada in ["42", "doze"]:
    print("converter:", entrada)
    print("  resultado:", converter(entrada))


# --- Vários except e acesso à mensagem de erro --------------------------------------
def dividir(a, b):
    try:
        return a / b
    except ZeroDivisionError as erro:     # "as" dá acesso ao objeto da exceção
        print("  divisão por zero:", erro)
    except TypeError as erro:
        print("  tipos incompatíveis:", erro)
    return None


print("dividir(10, 2) =", dividir(10, 2))
print("dividir(10, 0) =", dividir(10, 0))
print("dividir(10, 'x') =", dividir(10, "x"))


# --- Lançar uma exceção com raise -------------------------------------------------------
def validar_nota(nota):
    if not 0 <= nota <= 10:
        raise ValueError(f"nota inválida: {nota}")
    return nota


for nota in [8.5, 12]:
    try:
        print("nota aceita:", validar_nota(nota))
    except ValueError as erro:
        print("erro:", erro)


# --- Exceção própria: uma classe que herda de Exception ------------------------------
class SaldoInsuficiente(Exception):
    pass


def sacar(saldo, valor):
    if valor > saldo:
        raise SaldoInsuficiente(f"saldo {saldo}, saque {valor}")
    return saldo - valor


try:
    sacar(100, 250)
except SaldoInsuficiente as erro:
    print("exceção própria:", erro)

# Uma exceção que não é tratada encerra o programa e mostra o "traceback"
# (a pilha de chamadas), como o stack trace do Java.


# Saída:
# converter: 42
#   '42' convertido com sucesso
#   (fim da tentativa)
#   resultado: 42
# converter: doze
#   'doze' não é um inteiro
#   (fim da tentativa)
#   resultado: None
# dividir(10, 2) = 5.0
#   divisão por zero: division by zero
# dividir(10, 0) = None
#   tipos incompatíveis: unsupported operand type(s) for /: 'int' and 'str'
# dividir(10, 'x') = None
# nota aceita: 8.5
# erro: nota inválida: 12
# exceção própria: saldo 100, saque 250
#
# Equivalente em Java:
# try { ... } catch (NumberFormatException e) { ... } finally { ... }
# throw new IllegalArgumentException("nota inválida");
# class SaldoInsuficiente extends Exception { ... }
# // Em Java, exceções verificadas exigem try/catch ou "throws" na assinatura.
