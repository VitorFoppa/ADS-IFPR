notas = [7, 8, 5, 10, 6]
zeros = [0] * 4
vazio = []

print("--- Declaracao e inicializacao ---")
print("notas =", notas)
print("zeros =", zeros)
print("vazio =", vazio)

print("\n--- Tamanho ---")
print("tamanho de notas =", len(notas))
print("tamanho de vazio =", len(vazio))

print("\n--- Acesso por indice ---")
print("primeiro =", notas[0])
print("terceiro =", notas[2])
print("ultimo =", notas[len(notas) - 1])
notas[1] = 9
print("apos notas[1] = 9:", notas)

print("\n--- Percurso com indice (for) ---")
for i in range(len(notas)):
    print("notas[" + str(i) + "] =", notas[i])

print("\n--- Percurso direto (for each) ---")
for n in notas:
    print(n, end=" ")
print()

print("\n--- Soma, maior e media ---")
soma = 0
maior = notas[0]
for n in notas:
    soma += n
    if n > maior:
        maior = n
print("soma =", soma)
print("maior =", maior)
print("media =", soma / len(notas))

print("\n--- Indice fora dos limites ---")
indice = 5
if indice >= 0 and indice < len(notas):
    print("valor =", notas[indice])
else:
    print("indice " + str(indice) + " invalido (tamanho " + str(len(notas)) + ")")

print("\n--- Tamanho fixo ---")
fixo = [10, 20, 30]
print("fixo =", fixo, "tamanho =", len(fixo))
ampliado = fixo + [0]
print("ampliado =", ampliado, "tamanho =", len(ampliado))
print("fixo continua =", fixo)

print("\n--- Tamanho dinamico ---")
lista = [1, 2, 3]
print("lista =", lista, "tamanho =", len(lista))
lista.append(4)
print("apos append(4):", lista, "tamanho =", len(lista))
lista.remove(2)
print("apos remove(2):", lista, "tamanho =", len(lista))
lista.insert(0, 0)
print("apos insert(0, 0):", lista, "tamanho =", len(lista))