s1 = "Ola"
s2 = "Mundo"
frase = "  Programacao em Java  "

print("--- Declaracao e tamanho ---")
print("s1 =", s1)
print("s2 =", s2)
print("tamanho de s2 =", len(s2))

print("\n--- Concatenacao ---")
print("s1 + s2 =", s1 + s2)
print("s1 + espaco + s2 =", s1 + " " + s2)
print("s1 repetido 3x =", s1 * 3)
print("s1 + numero =", s1 + " " + str(2026))

print("\n--- Acesso a caracteres ---")
print("primeiro caractere de s2 =", s2[0])
print("ultimo caractere de s2 =", s2[-1])
print("trecho de s2 (1 a 3) =", s2[1:4])

print("\n--- Comparacao ---")
a = "Ola"
b = "Ola"
c = "ola"
print("a =", a + ", b =", b + ", c =", c)
print("a igual a b =", str(a == b).lower())
print("a igual a c =", str(a == c).lower())
print("a igual a c (ignorando maiusculas) =", str(a.lower() == c.lower()).lower())
print("a menor que c =", str(a < c).lower())
print("Ana menor que Bia =", str("Ana" < "Bia").lower())

print("\n--- Principais operacoes ---")
limpa = frase.strip()
print("sem espacos nas pontas = [" + limpa + "]")
print("maiusculas =", limpa.upper())
print("minusculas =", limpa.lower())
print("posicao de Java =", limpa.find("Java"))
print("posicao de Python =", limpa.find("Python"))
print("contem em =", str("em" in limpa).lower())
print("comeca com Prog =", str(limpa.startswith("Prog")).lower())
print("termina com Java =", str(limpa.endswith("Java")).lower())
print("trocando Java por Python =", limpa.replace("Java", "Python"))

print("\n--- Dividir e juntar ---")
partes = limpa.split(" ")
print("quantidade de partes =", len(partes))
for p in partes:
    print("parte:", p)
print("juntando =", ", ".join(partes))

print("\n--- Inverter e percorrer ---")
print("s1 invertida =", s1[::-1])
for ch in s2:
    print(ch, end=" ")
print()

print("\n--- Imutabilidade ---")
print("s1.upper() =", s1.upper())
print("s1 continua =", s1)