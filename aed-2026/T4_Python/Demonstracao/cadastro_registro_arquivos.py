from dataclasses import dataclass


@dataclass
class Aluno:
    nome: str
    matricula: str
    nota: float


ARQUIVO = "alunos.txt"

n = int(input("Quantos alunos? "))
turma = []
for i in range(n):
    print("\nAluno", i + 1)
    nome = input("Nome: ")
    matricula = input("Matricula: ")
    nota = float(input("Nota: "))
    turma.append(Aluno(nome, matricula, nota))

with open(ARQUIVO, "w") as f:
    for a in turma:
        f.write(a.nome + ";" + a.matricula + ";" + str(a.nota) + "\n")
print("\n" + str(len(turma)) + " alunos gravados em " + ARQUIVO)

lidos = []
try:
    with open(ARQUIVO, "r") as f:
        for linha in f:
            if linha.strip() == "":
                continue
            partes = linha.strip().split(";")
            lidos.append(Aluno(partes[0], partes[1], float(partes[2])))
except FileNotFoundError:
    print("erro: arquivo nao encontrado")

print("\n--- Alunos com nota >= 6.0 ---")
encontrou = False
for a in lidos:
    if a.nota >= 6.0:
        print(f"{a.nome:<10} {a.matricula}  {a.nota:.2f}")
        encontrou = True
if not encontrou:
    print("nenhum aluno")