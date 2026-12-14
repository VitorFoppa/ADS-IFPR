a = 17
b = 5

print("--- Aritmeticos (a = 17, b = 5) ---")
print("a + b  =", a + b)
print("a - b  =", a - b)
print("a * b  =", a * b)
print("a / b  =", a / b)
print("a // b =", a // b)
print("a % b  =", a % b)
print("a ** 2 =", a ** 2)

print("\n--- Relacionais ---")
print("a == b =", str(a == b).lower())
print("a != b =", str(a != b).lower())
print("a > b  =", str(a > b).lower())
print("a < b  =", str(a < b).lower())
print("a >= b =", str(a >= b).lower())
print("a <= b =", str(a <= b).lower())

print("\n--- Logicos ---")
print("a > 10 and b < 10 =", str(a > 10 and b < 10).lower())
print("a > 10 and b > 10 =", str(a > 10 and b > 10).lower())
print("a < 10 or b < 10  =", str(a < 10 or b < 10).lower())
print("not (a > b)       =", str(not (a > b)).lower())

print("\n--- Atribuicao ---")
c = 10
print("c = 10  ->", c)
c += 5
print("c += 5  ->", c)
c -= 3
print("c -= 3  ->", c)
c *= 2
print("c *= 2  ->", c)
c //= 4
print("c /= 4  ->", c)
c %= 4
print("c %= 4  ->", c)
c += 1
print("c + 1   ->", c)

print("\n--- Precedencia ---")
print("2 + 3 * 4              =", 2 + 3 * 4)
print("(2 + 3) * 4            =", (2 + 3) * 4)
print("10 - 4 - 3             =", 10 - 4 - 3)
print("10 + 20 / 5 % 3        =", 10 + 20 // 5 % 3)
print("a + b > 20             =", str(a + b > 20).lower())
print("true || false && false =", str(True or False and False).lower())