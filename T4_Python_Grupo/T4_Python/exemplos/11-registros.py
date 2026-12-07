"""11 - Registros: agrupar dados heterogêneos.

Python não tem struct. As opções mais comuns são:
- dataclass: uma classe que só guarda dados (equivale ao record do Java);
- dicionário: pares chave e valor, sem estrutura fixa;
- classe comum, com __init__, como as classes do Java.

Como executar:  python3 11-registros.py
"""

from dataclasses import dataclass      # import: traz um recurso da biblioteca padrão


# --- dataclass: declara os campos e seus tipos -------------------------------------
# O construtor, a impressão legível e a comparação por conteúdo são gerados
# automaticamente.
@dataclass
class Aluno:
    nome: str
    matricula: str
    nota: float


a1 = Aluno("Ana Souza", "2026001", 8.5)        # sem "new"
a2 = Aluno("Bruno Lima", "2026002", 5.5)
print("registro:", a1)
print("campo:", a1.nome, "| nota:", a1.nota)

a2.nota = 6.0                                   # campos podem ser alterados
print("depois de alterar:", a2)

copia = Aluno("Ana Souza", "2026001", 8.5)
print("mesmo conteúdo (==):", a1 == copia, "| mesmo objeto (is):", a1 is copia)

# --- Vetor de registros -------------------------------------------------------------
turma = [a1, a2, Aluno("Carla Dias", "2026003", 9.0)]
for aluno in turma:
    print(f"{aluno.matricula} - {aluno.nome}: {aluno.nota:.1f}")

media = sum(aluno.nota for aluno in turma) / len(turma)
print(f"média da turma: {media:.2f}")

# --- Dicionário: alternativa rápida, sem declarar campos ---------------------------
professor = {"nome": "Carlos", "disciplina": "AED", "turmas": 2}
professor["turmas"] += 1
print("dicionário:", professor, "| disciplina:", professor["disciplina"])


# --- Classe comum, como em Java ---------------------------------------------------
class Disciplina:
    def __init__(self, nome, carga_horaria):    # construtor; self equivale ao this
        self.nome = nome
        self.carga_horaria = carga_horaria


aed = Disciplina("Algoritmos e Estruturas de Dados", 80)
print("classe comum:", aed.nome, "-", aed.carga_horaria, "h")


# Saída:
# registro: Aluno(nome='Ana Souza', matricula='2026001', nota=8.5)
# campo: Ana Souza | nota: 8.5
# depois de alterar: Aluno(nome='Bruno Lima', matricula='2026002', nota=6.0)
# mesmo conteúdo (==): True | mesmo objeto (is): False
# 2026001 - Ana Souza: 8.5
# 2026002 - Bruno Lima: 6.0
# 2026003 - Carla Dias: 9.0
# média da turma: 7.83
# dicionário: {'nome': 'Carlos', 'disciplina': 'AED', 'turmas': 3} | disciplina: AED
# classe comum: Algoritmos e Estruturas de Dados - 80 h
#
# Equivalente em Java:
# class Aluno { String nome; String matricula; double nota; }   // registro simples
# record Aluno(String nome, String matricula, double nota) {}   // desde o Java 16
# Aluno a1 = new Aluno("Ana Souza", "2026001", 8.5);
