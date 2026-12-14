"""Média de um vetor.

Lê uma quantidade n de números reais, guarda os números numa lista
(o "vetor" do Python) e mostra a média, o maior e o menor valor,
além dos elementos acima da média.
"""


def ler_inteiro_positivo(mensagem):
    """Lê um número inteiro maior que zero, repetindo até a entrada ser válida."""
    # Python não tem do-while. O equivalente é "while True" com uma saída
    # no meio do laço (aqui, o "return").
    while True:
        texto = input(mensagem)       # input() SEMPRE devolve texto (str)
        try:                          # try/except equivale ao try/catch do Java
            valor = int(texto)        # int() converte o texto para inteiro
        except ValueError:            # erro lançado quando o texto não é um número
            print("Digite um número inteiro.")
            continue                  # volta ao início do laço
        if valor > 0:
            return valor
        print("O número deve ser maior que zero.")


def ler_real(mensagem):
    """Lê um número real. Aceita vírgula ou ponto como separador decimal."""
    while True:
        texto = input(mensagem)
        try:
            # float() só entende ponto ("7.5"); trocamos a vírgula por ponto
            # para aceitar também o formato brasileiro ("7,5").
            return float(texto.replace(",", "."))
        except ValueError:
            print("Digite um número real, por exemplo 7.5 ou 7,5.")


def calcular_media(valores):
    """Devolve a média aritmética dos valores da lista."""
    soma = 0.0
    for valor in valores:             # "para cada valor da lista", como o for-each do Java
        soma += valor                 # Python não tem ++; usa-se +=
    return soma / len(valores)        # len() dá o tamanho; "/" sempre dá resultado real
    # Atalho do Python, que faz o mesmo: return sum(valores) / len(valores)


def encontrar_maior_e_menor(valores):
    """Devolve dois valores de uma vez: o maior e o menor da lista."""
    maior = valores[0]
    menor = valores[0]
    for valor in valores[1:]:         # fatiamento: do segundo elemento (índice 1) até o fim
        if valor > maior:
            maior = valor
        if valor < menor:
            menor = valor
    return maior, menor               # devolve os dois juntos (uma tupla)
    # Atalho do Python: return max(valores), min(valores)


def acima_da_media(valores, media):
    """Devolve uma nova lista só com os valores maiores que a média."""
    # Compreensão de lista: "monte uma lista com cada valor de valores, se
    # valor > media". Em Java, com vetores de tamanho fixo, seriam duas
    # passagens: uma para contar quantos são e outra para preencher.
    return [valor for valor in valores if valor > media]


def formatar(numero):
    """Mostra o número sem casas decimais desnecessárias (8.0 vira 8)."""
    return f"{numero:g}"              # :g = formato "geral", sem zeros sobrando


def main():
    n = ler_inteiro_positivo("Quantos números? ")

    valores = []                      # lista vazia: o tamanho é dinâmico
    for i in range(n):                # i vai de 0 a n-1, como for (int i = 0; i < n; i++)
        # f-string: o que está entre chaves é calculado e inserido no texto
        numero = ler_real(f"Número {i + 1}: ")
        valores.append(numero)        # append() acrescenta no fim; a lista cresce sozinha

    media = calcular_media(valores)
    maior, menor = encontrar_maior_e_menor(valores)   # recebe os dois valores devolvidos
    acima = acima_da_media(valores, media)

    print()                           # linha em branco
    print(f"Média: {media:.2f}")      # :.2f = duas casas decimais, como o %.2f do printf
    print(f"Maior valor: {formatar(maior)}")
    print(f"Menor valor: {formatar(menor)}")

    if acima:                         # uma lista vazia conta como "falso" num if
        # join() junta os textos da lista, separados por ", "
        print("Acima da média:", ", ".join(formatar(v) for v in acima))
    else:
        print("Nenhum valor acima da média.")


# Este if faz main() rodar só quando o arquivo é executado diretamente
# (python3 media_vetor.py), e não quando ele é importado por outro arquivo,
# como acontece nos testes com pytest.
if __name__ == "__main__":
    main()
