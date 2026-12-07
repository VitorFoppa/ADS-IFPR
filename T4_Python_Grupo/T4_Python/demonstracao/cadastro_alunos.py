"""Cadastro com registros e arquivo.

Define um registro Aluno (nome, matrícula e nota), lê os dados de alguns
alunos, guarda-os numa lista de registros, grava a lista num arquivo de
texto e, em seguida, lê o arquivo e mostra os alunos com nota igual ou
superior a 6,0.
"""

from dataclasses import dataclass     # import: traz um recurso da biblioteca padrão

# Constantes: Python não tem "final". Por convenção, nomes em MAIÚSCULAS
# indicam valores que não devem ser alterados.
ARQUIVO = "alunos.txt"
NOTA_MINIMA = 6.0
SEPARADOR = ";"


# @dataclass gera automaticamente o construtor, a impressão legível e a
# comparação por conteúdo. É o equivalente a um record do Java.
@dataclass
class Aluno:
    nome: str
    matricula: str                    # texto, para manter zeros à esquerda (ex.: "0042")
    nota: float


def ler_inteiro_positivo(mensagem):
    """Lê um número inteiro maior que zero, repetindo até a entrada ser válida."""
    while True:
        try:
            valor = int(input(mensagem))
        except ValueError:
            print("Digite um número inteiro.")
            continue
        if valor > 0:
            return valor
        print("O número deve ser maior que zero.")


def ler_texto(mensagem):
    """Lê um texto não vazio e sem o caractere separador do arquivo."""
    while True:
        texto = input(mensagem).strip()   # strip() remove espaços nas pontas
        if not texto:                     # texto vazio conta como "falso"
            print("Este campo não pode ficar vazio.")
        elif SEPARADOR in texto:          # "in" verifica se o caractere aparece no texto
            print(f'Não use o caractere "{SEPARADOR}".')
        else:
            return texto


def ler_nota(mensagem):
    """Lê uma nota entre 0 e 10. Aceita vírgula ou ponto como separador decimal."""
    while True:
        try:
            nota = float(input(mensagem).replace(",", "."))
        except ValueError:
            print("Digite um número, por exemplo 7,5.")
            continue
        if 0 <= nota <= 10:               # comparação encadeada: 0 <= nota E nota <= 10
            return nota
        print("A nota deve estar entre 0 e 10.")


def ler_alunos(quantidade):
    """Lê os dados de vários alunos e devolve uma lista de registros Aluno."""
    alunos = []
    for i in range(quantidade):
        print(f"Aluno {i + 1}")
        nome = ler_texto("  Nome: ")
        matricula = ler_texto("  Matrícula: ")
        nota = ler_nota("  Nota: ")
        alunos.append(Aluno(nome, matricula, nota))   # sem "new": basta chamar a classe
    return alunos


def gravar_arquivo(alunos, caminho):
    """Grava um aluno por linha, no formato nome;matrícula;nota."""
    # "with" abre o arquivo e o fecha automaticamente no fim do bloco, mesmo se
    # ocorrer um erro (como o try-with-resources do Java). "w" = escrita.
    with open(caminho, "w", encoding="utf-8") as arquivo:
        for aluno in alunos:
            arquivo.write(f"{aluno.nome}{SEPARADOR}{aluno.matricula}{SEPARADOR}{aluno.nota}\n")


def ler_arquivo(caminho):
    """Lê o arquivo gravado e devolve uma lista de registros Aluno."""
    alunos = []
    with open(caminho, "r", encoding="utf-8") as arquivo:   # "r" = leitura
        for linha in arquivo:             # percorre o arquivo linha por linha
            # strip() tira a quebra de linha; split() separa os três campos.
            # Os três valores são recebidos de uma vez (desempacotamento).
            nome, matricula, nota = linha.strip().split(SEPARADOR)
            alunos.append(Aluno(nome, matricula, float(nota)))
    return alunos


def filtrar_por_nota(alunos, nota_minima=NOTA_MINIMA):
    """Devolve os alunos com nota igual ou superior à nota mínima."""
    # nota_minima tem valor padrão: pode ser omitida na chamada.
    return [aluno for aluno in alunos if aluno.nota >= nota_minima]


def main():
    quantidade = ler_inteiro_positivo("Quantos alunos? ")
    alunos = ler_alunos(quantidade)

    # Python não tem exceções verificadas: nada obriga este try. Ele está aqui
    # para mostrar uma mensagem amigável se o arquivo não puder ser gravado ou lido.
    try:
        gravar_arquivo(alunos, ARQUIVO)
        print(f"\n{len(alunos)} aluno(s) gravado(s) em {ARQUIVO}.")
        lidos = ler_arquivo(ARQUIVO)
    except OSError as erro:               # OSError reúne os erros de arquivo
        print(f"Erro ao acessar {ARQUIVO}: {erro}")
        return

    selecionados = filtrar_por_nota(lidos)
    print(f"\nAlunos com nota igual ou superior a {NOTA_MINIMA:.1f}:")
    if not selecionados:
        print("  Nenhum aluno.")
    for aluno in selecionados:
        print(f"  {aluno.matricula} - {aluno.nome}: {aluno.nota:.1f}")


if __name__ == "__main__":
    main()
