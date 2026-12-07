"""03 - Entrada e saída: leitura do teclado e escrita formatada na tela.

input() lê uma linha do teclado e SEMPRE devolve texto (str). Para números,
é preciso converter com int() ou float().

Como executar:  python3 03-entrada_saida.py
(o programa pede um nome, uma idade e uma altura)
"""

# --- Entrada -----------------------------------------------------------------
nome = input("Nome: ")
idade = int(input("Idade: "))                         # texto -> inteiro
altura = float(input("Altura em metros: ").replace(",", "."))   # aceita 1,75

# --- Saída simples: vírgulas separam os valores com um espaço ---------------
print("Olá,", nome)

# --- sep e end mudam o separador e o final da linha -------------------------
print("a", "b", "c", sep="-", end="!\n")

# --- f-string: o que está entre chaves é calculado e inserido no texto ------
print(f"{nome} tem {idade} anos e fará {idade + 1} no ano que vem.")

# --- Formatação de números dentro da f-string --------------------------------
print(f"Altura com duas casas: {altura:.2f} m")       # como o %.2f do printf
print(f"Idade com 5 dígitos:   {idade:05d}")          # completa com zeros
print(f"Milhar com separador:  {1234567:,}")          # 1,234,567
print(f"Porcentagem:           {0.256:.1%}")          # 25.6%

# --- Alinhamento: < à esquerda, > à direita, ^ centralizado -----------------
print(f"[{'Python':<10}] [{'Python':>10}] [{'Python':^10}]")


# Execução de exemplo (digitando Ana, 20 e 1,75):
# Nome: Ana
# Idade: 20
# Altura em metros: 1,75
# Olá, Ana
# a-b-c!
# Ana tem 20 anos e fará 21 no ano que vem.
# Altura com duas casas: 1.75 m
# Idade com 5 dígitos:   00020
# Milhar com separador:  1,234,567
# Porcentagem:           25.6%
# [Python    ] [    Python] [  Python  ]
#
# Equivalente em Java:
# Scanner entrada = new Scanner(System.in);
# String nome = entrada.nextLine();
# int idade = entrada.nextInt();
# System.out.printf("%s tem %d anos%n", nome, idade);
# System.out.printf("Altura com duas casas: %.2f m%n", altura);
