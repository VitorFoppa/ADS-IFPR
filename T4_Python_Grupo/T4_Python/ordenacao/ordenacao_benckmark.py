"""
Benchmark de algoritmos de ordenação.

Fluxo:
  1. Gera 10.000 números aleatórios e grava em 'numeros.txt'
  2. Lê os números do arquivo
  3. Ordena com Bubble, Insertion, Selection, Merge e Quick Sort
  4. Mede tempo, uso de memória e CPU de cada algoritmo
  5. Grava o relatório em 'resultados.txt'

Dependências: apenas a biblioteca padrão do Python.
"""

import random
import time
import tracemalloc

ARQUIVO_NUMEROS = "numeros.txt"
ARQUIVO_RESULTADOS = "resultados.txt"
QUANTIDADE = 10_000


# ---------------------------------------------------------------------------
# Arquivo: geração e leitura
# ---------------------------------------------------------------------------
def gerar_numeros(quantidade=QUANTIDADE, arquivo=ARQUIVO_NUMEROS):
    """Gera uma sequência aleatória e grava no arquivo (um número por linha)."""
    numeros = [random.randint(0, 100_000) for _ in range(quantidade)]
    with open(arquivo, "w", encoding="utf-8") as f:
        for n in numeros:
            f.write(f"{n}\n")
    print(f"{quantidade} números gerados e gravados em '{arquivo}'.")


def ler_numeros(arquivo=ARQUIVO_NUMEROS):
    """Lê os números do arquivo e devolve uma lista de inteiros."""
    with open(arquivo, "r", encoding="utf-8") as f:
        return [int(linha) for linha in f if linha.strip()]


# ---------------------------------------------------------------------------
# Algoritmos de ordenação (todos retornam uma NOVA lista ordenada)
# ---------------------------------------------------------------------------
def bubble_sort(lista):
    v = list(lista)
    n = len(v)
    for i in range(n - 1):
        trocou = False
        for j in range(n - 1 - i):
            if v[j] > v[j + 1]:
                v[j], v[j + 1] = v[j + 1], v[j]
                trocou = True
        if not trocou:  # já ordenado, para antes
            break
    return v


def insertion_sort(lista):
    v = list(lista)
    for i in range(1, len(v)):
        chave = v[i]
        j = i - 1
        while j >= 0 and v[j] > chave:
            v[j + 1] = v[j]
            j -= 1
        v[j + 1] = chave
    return v


def selection_sort(lista):
    v = list(lista)
    n = len(v)
    for i in range(n - 1):
        menor = i
        for j in range(i + 1, n):
            if v[j] < v[menor]:
                menor = j
        if menor != i:
            v[i], v[menor] = v[menor], v[i]
    return v


def merge_sort(lista):
    if len(lista) <= 1:
        return list(lista)

    meio = len(lista) // 2
    esquerda = merge_sort(lista[:meio])
    direita = merge_sort(lista[meio:])

    resultado = []
    i = j = 0
    while i < len(esquerda) and j < len(direita):
        if esquerda[i] <= direita[j]:
            resultado.append(esquerda[i])
            i += 1
        else:
            resultado.append(direita[j])
            j += 1
    resultado.extend(esquerda[i:])
    resultado.extend(direita[j:])
    return resultado


def quick_sort(lista):
    if len(lista) <= 1:
        return list(lista)

    pivo = lista[len(lista) // 2]
    menores = [x for x in lista if x < pivo]
    iguais = [x for x in lista if x == pivo]
    maiores = [x for x in lista if x > pivo]
    return quick_sort(menores) + iguais + quick_sort(maiores)


# ---------------------------------------------------------------------------
# Medição
# ---------------------------------------------------------------------------
def medir(funcao, dados):
    """
    Executa 'funcao' sobre 'dados' e devolve um dicionário com:
      - tempo real (s)
      - tempo de CPU (s) e uso médio de CPU (%)
      - pico de memória (KB)

    A memória é medida numa segunda execução, pois o tracemalloc
    deixa o código mais lento e distorceria o tempo.
    """
    # 1) Tempo e CPU (sem tracemalloc)
    inicio_real = time.perf_counter()
    inicio_cpu = time.process_time()
    resultado = funcao(dados)
    tempo_real = time.perf_counter() - inicio_real
    tempo_cpu = time.process_time() - inicio_cpu
    uso_cpu = (tempo_cpu / tempo_real * 100) if tempo_real > 0 else 0.0

    # Confere se a ordenação está correta
    assert resultado == sorted(dados), f"{funcao.__name__} ordenou incorretamente!"

    # 2) Memória (com tracemalloc)
    tracemalloc.start()
    funcao(dados)
    _, pico = tracemalloc.get_traced_memory()
    tracemalloc.stop()

    return {
        "tempo_real": tempo_real,
        "tempo_cpu": tempo_cpu,
        "uso_cpu": uso_cpu,
        "pico_memoria_kb": pico / 1024,
    }


def executar_benchmark(dados, arquivo=ARQUIVO_RESULTADOS):
    """Roda todos os algoritmos, mostra na tela e grava o relatório em txt."""
    algoritmos = [
        ("Bubble Sort", bubble_sort),
        ("Insertion Sort", insertion_sort),
        ("Selection Sort", selection_sort),
        ("Merge Sort", merge_sort),
        ("Quick Sort", quick_sort),
    ]

    linhas = [
        f"Benchmark de ordenação - {len(dados)} números",
        "=" * 78,
        f"{'Algoritmo':<16}{'Tempo (s)':>12}{'CPU (s)':>12}"
        f"{'CPU (%)':>10}{'Memória pico (KB)':>20}",
        "-" * 78,
    ]

    for nome, funcao in algoritmos:
        print(f"Executando {nome}...")
        r = medir(funcao, dados)
        linhas.append(
            f"{nome:<16}{r['tempo_real']:>12.4f}{r['tempo_cpu']:>12.4f}"
            f"{r['uso_cpu']:>10.1f}{r['pico_memoria_kb']:>20.1f}"
        )

    linhas.append("=" * 78)
    relatorio = "\n".join(linhas)

    with open(arquivo, "w", encoding="utf-8") as f:
        f.write(relatorio + "\n")

    print("\n" + relatorio)
    print(f"\nResultados gravados em '{arquivo}'.")


# ---------------------------------------------------------------------------
# Programa principal
# ---------------------------------------------------------------------------
def main():
    gerar_numeros()
    numeros = ler_numeros()
    print(f"{len(numeros)} números lidos do arquivo.\n")
    executar_benchmark(numeros)


if __name__ == "__main__":
    main()