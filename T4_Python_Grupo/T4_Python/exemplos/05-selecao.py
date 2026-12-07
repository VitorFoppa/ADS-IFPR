"""05 - Estruturas de seleção: if, if-else, seleção encadeada e seleção múltipla.

Em Python não há chaves nem parênteses obrigatórios: os dois-pontos (:) abrem
o bloco, e a INDENTAÇÃO (4 espaços) define o que está dentro dele.

Como executar:  python3 05-selecao.py
"""

nota = 7.5

# --- if simples -------------------------------------------------------------
if nota >= 6:
    print("if: nota suficiente")

# --- if-else ------------------------------------------------------------------
if nota >= 9:
    print("if-else: excelente")
else:
    print("if-else: não chegou a 9")

# --- Seleção encadeada: else if vira elif ------------------------------------
for valor in (9.5, 7.0, 4.0, 2.0):
    if valor >= 9:
        situacao = "excelente"
    elif valor >= 6:
        situacao = "aprovado"
    elif valor >= 4:
        situacao = "recuperação"
    else:
        situacao = "reprovado"
    print(f"elif: nota {valor} -> {situacao}")

# --- Operador ternário: valor_se_verdadeiro if condição else valor_se_falso ---
paridade = "par" if 8 % 2 == 0 else "ímpar"
print("ternário: 8 é", paridade)

# --- Seleção múltipla: match/case (desde o Python 3.10) ----------------------
# Não existe switch. O match não tem "queda" para o caso seguinte (fall-through),
# por isso não usa break.
for opcao in (1, 2, 3, 7):
    match opcao:
        case 1:
            print(f"match: opção {opcao} -> rotacionar")
        case 2 | 3:                         # 2 OU 3
            print(f"match: opção {opcao} -> espelhar")
        case _:                             # qualquer outro valor (default)
            print(f"match: opção {opcao} -> inválida")

# Antes do 3.10, a seleção múltipla era feita com if/elif/else, ou com um
# dicionário que associa cada opção a um valor:
acoes = {1: "rotacionar", 2: "espelhar", 3: "espelhar"}
print("dicionário: opção 2 ->", acoes.get(2, "inválida"))


# Saída:
# if: nota suficiente
# if-else: não chegou a 9
# elif: nota 9.5 -> excelente
# elif: nota 7.0 -> aprovado
# elif: nota 4.0 -> recuperação
# elif: nota 2.0 -> reprovado
# ternário: 8 é par
# match: opção 1 -> rotacionar
# match: opção 2 -> espelhar
# match: opção 3 -> espelhar
# match: opção 7 -> inválida
# dicionário: opção 2 -> espelhar
#
# Equivalente em Java:
# if (nota >= 9) { ... } else if (nota >= 6) { ... } else { ... }
# String paridade = (8 % 2 == 0) ? "par" : "ímpar";
# switch (opcao) {
#     case 1: ...; break;
#     case 2: case 3: ...; break;
#     default: ...;
# }
