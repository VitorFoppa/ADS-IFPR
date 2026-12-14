idade = 20
nota = 7.5
dia = 3

print("--- if simples ---")
if idade >= 18:
    print("Maior de idade")

print("\n--- if-else ---")
if nota >= 6:
    print("Aprovado")
else:
    print("Reprovado")

print("\n--- Selecao encadeada ---")
if nota >= 9:
    print("Conceito A")
elif nota >= 7:
    print("Conceito B")
elif nota >= 5:
    print("Conceito C")
else:
    print("Conceito D")

print("\n--- Selecao multipla ---")
match dia:
    case 1:
        print("Dia: Domingo")
    case 2:
        print("Dia: Segunda-feira")
    case 3:
        print("Dia: Terca-feira")
    case 4:
        print("Dia: Quarta-feira")
    case 5:
        print("Dia: Quinta-feira")
    case 6:
        print("Dia: Sexta-feira")
    case 7:
        print("Dia: Sabado")
    case _:
        print("Dia invalido")

match dia:
    case 1 | 7:
        print("Tipo: Fim de semana")
    case 2 | 3 | 4 | 5 | 6:
        print("Tipo: Dia util")
    case _:
        print("Tipo: Invalido")