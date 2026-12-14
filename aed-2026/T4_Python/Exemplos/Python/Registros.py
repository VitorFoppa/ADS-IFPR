from dataclasses import dataclass


class Aluno:
    def __init__(self, nome, idade, nota):
        self.nome = nome
        self.idade = idade
        self.nota = nota


@dataclass
class Livro:
    titulo: str
    paginas: int
    preco: float


def mostrar(a):
    print("Nome:", a.nome, "| Idade:", a.idade, "| Nota:", a.nota)


def aumentar_nota(a):
    a.nota = a.nota + 1.0


print("--- Registro (classe comum) ---")
a1 = Aluno("Ana", 20, 8.5)
print("nome =", a1.nome)
print("idade =", a1.idade)
print("nota =", a1.nota)

print("\n--- Alterando um campo ---")
a1.nota = 9.0
print("nota apos alterar =", a1.nota)

print("\n--- Registro dentro de funcao ---")
mostrar(a1)
aumentar_nota(a1)
mostrar(a1)

print("\n--- Dois registros independentes ---")
a2 = Aluno("Bruno", 22, 6.0)
mostrar(a1)
mostrar(a2)

print("\n--- Referencia (mesmo objeto) ---")
a3 = a1
a3.nome = "Carla"
print("a1.nome =", a1.nome)
print("a3.nome =", a3.nome)

print("\n--- Registro moderno (dataclass) ---")
l1 = Livro("Python Basico", 300, 59.9)
l2 = Livro("Python Basico", 300, 59.9)
print("l1 =", l1)
print("titulo =", l1.titulo)
print("l1 igual a l2 =", str(l1 == l2).lower())

print("\n--- Vetor de registros ---")
turma = [Aluno("Ana", 20, 8.5), Aluno("Bruno", 22, 6.0), Aluno("Carla", 21, 9.5)]
soma = 0
for a in turma:
    print(a.nome, "tem nota", a.nota)
    soma += a.nota
print("media da turma =", soma / len(turma))