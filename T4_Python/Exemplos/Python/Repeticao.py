print("--- while (teste no inicio) ---")
i = 1
while i <= 5:
    print("i =", i)
    i += 1

print("\n--- do-while (teste no final) ---")
j = 10
while True:
    print("j =", j)
    j += 1
    if not (j <= 5):
        break

print("\n--- for (com contador) ---")
for k in range(1, 6):
    print("k =", k)

print("\n--- for com passo 2 (decrescente) ---")
for m in range(10, 0, -2):
    print("m =", m)

print("\n--- break e continue ---")
for n in range(1, 11):
    if n % 2 == 0:
        continue
    if n > 7:
        break
    print("n =", n)

print("\n--- Soma de 1 a 5 ---")
soma = 0
for p in range(1, 6):
    soma += p
print("soma =", soma)