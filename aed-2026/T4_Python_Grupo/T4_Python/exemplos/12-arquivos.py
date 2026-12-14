"""12 - Arquivos: leitura e escrita de arquivos de texto.

O comando with abre o arquivo e o fecha automaticamente no fim do bloco,
mesmo se ocorrer um erro (equivale ao try-with-resources do Java).

Modos de abertura: "w" escreve (apaga o conteúdo anterior), "a" acrescenta
no fim, "r" lê. Sempre informe a codificação (encoding="utf-8").

Como executar:  python3 12-arquivos.py
(o programa cria o arquivo exemplo_arquivo.txt na pasta atual)
"""

NOME = "exemplo_arquivo.txt"

# --- Escrita ("w"): cria o arquivo ou apaga o que havia -------------------------------
with open(NOME, "w", encoding="utf-8") as arquivo:
    arquivo.write("Ana Souza;8.5\n")          # write não pula linha sozinho
    arquivo.write("Bruno Lima;5.5\n")
    arquivo.write(str(42) + "\n")             # números precisam virar texto

# --- Acréscimo ("a"): escreve no fim, mantendo o conteúdo ----------------------------
with open(NOME, "a", encoding="utf-8") as arquivo:
    arquivo.write("Carla Dias;9.0\n")

# --- Leitura do arquivo inteiro de uma vez ------------------------------------------
with open(NOME, "r", encoding="utf-8") as arquivo:
    conteudo = arquivo.read()
print("conteúdo completo:")
print(conteudo, end="")

# --- Leitura linha a linha (o jeito mais comum) -------------------------------------
print("linha a linha, separando os campos:")
with open(NOME, "r", encoding="utf-8") as arquivo:
    for numero, linha in enumerate(arquivo, start=1):
        linha = linha.strip()                 # tira a quebra de linha (\n)
        if ";" in linha:
            nome, nota = linha.split(";")
            print(f"  linha {numero}: {nome} tirou {float(nota):.1f}")
        else:
            print(f"  linha {numero}: valor avulso {linha}")

# --- Todas as linhas numa lista ---------------------------------------------------------
with open(NOME, "r", encoding="utf-8") as arquivo:
    linhas = arquivo.readlines()
print("quantidade de linhas:", len(linhas))

# --- Arquivo inexistente: lança FileNotFoundError -----------------------------------
try:
    with open("nao_existe.txt", "r", encoding="utf-8") as arquivo:
        print(arquivo.read())
except FileNotFoundError:
    print("arquivo nao_existe.txt não encontrado")


# Saída:
# conteúdo completo:
# Ana Souza;8.5
# Bruno Lima;5.5
# 42
# Carla Dias;9.0
# linha a linha, separando os campos:
#   linha 1: Ana Souza tirou 8.5
#   linha 2: Bruno Lima tirou 5.5
#   linha 3: valor avulso 42
#   linha 4: Carla Dias tirou 9.0
# quantidade de linhas: 4
# arquivo nao_existe.txt não encontrado
#
# Equivalente em Java:
# FileWriter escrita = new FileWriter("exemplo_arquivo.txt");         // como "w"
# FileWriter acrescimo = new FileWriter("exemplo_arquivo.txt", true); // como "a"
# Scanner leitor = new Scanner(new FileReader("exemplo_arquivo.txt")); // como "r"
# while (leitor.hasNextLine()) { String linha = leitor.nextLine(); }
# // Em Java, IOException precisa ser tratada (try/catch ou throws).
