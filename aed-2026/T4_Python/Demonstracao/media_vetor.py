n = int(input("Quantos numeros deseja digitar? "))

numeros = []
for i in range(n):
    valor = float(input("Digite o numero " + str(i + 1) + ": "))
    numeros.append(valor)

soma = 0.0
maior = numeros[0]
menor = numeros[0]
for v in numeros:
    soma += v
    if v > maior:
        maior = v
    if v < menor:
        menor = v

media = soma / n

print("\n--- Resultados ---")
print("Vetor:", numeros)
print(f"Media: {media:.2f}")
print(f"Maior: {maior:.2f}")
print(f"Menor: {menor:.2f}")

print("Elementos acima da media:")
achou = False
for v in numeros:
    if v > media:
        print(f"  {v:.2f}")
        achou = True
if not achou:
    print("  nenhum")