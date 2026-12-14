import os

nome = "dados.txt"

print("--- Escrita (modo w) ---")
with open(nome, "w") as f:
    f.write("Ana;20;8.5\n")
    f.write("Bruno;22;6.0\n")
print("arquivo criado")

print("\n--- Acrescentar (modo a) ---")
with open(nome, "a") as f:
    f.write("Carla;21;9.5\n")
print("linha acrescentada")

print("\n--- Leitura completa (read) ---")
with open(nome, "r") as f:
    conteudo = f.read()
print(conteudo, end="")

print("\n--- Leitura linha por linha ---")
with open(nome, "r") as f:
    for linha in f:
        print("linha:", linha.strip())

print("\n--- Leitura em lista (readlines) ---")
with open(nome, "r") as f:
    linhas = f.readlines()
print("quantidade de linhas =", len(linhas))

print("\n--- Processando os dados ---")
soma = 0.0
with open(nome, "r") as f:
    for linha in f:
        partes = linha.strip().split(";")
        print(partes[0], "tem nota", partes[2])
        soma += float(partes[2])
print("media =", soma / len(linhas))

print("\n--- Arquivo existe ---")
print("existe =", str(os.path.exists(nome)).lower())

print("\n--- Arquivo inexistente ---")
try:
    with open("naoexiste.txt", "r") as f:
        print(f.read())
except FileNotFoundError:
    print("erro: arquivo nao encontrado")

print("\n--- Apagando ---")
os.remove(nome)
print("existe apos apagar =", str(os.path.exists(nome)).lower())