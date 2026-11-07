public class Operadores {
    public static void main(String[] args) {
        int a = 17;
        int b = 5;

        System.out.println("--- Aritmeticos (a = 17, b = 5) ---");
        System.out.println("a + b  = " + (a + b));
        System.out.println("a - b  = " + (a - b));
        System.out.println("a * b  = " + (a * b));
        System.out.println("a / b  = " + ((double) a / b));
        System.out.println("a // b = " + (a / b));
        System.out.println("a % b  = " + (a % b));
        System.out.println("a ** 2 = " + (a * a));

        System.out.println("\n--- Relacionais ---");
        System.out.println("a == b = " + (a == b));
        System.out.println("a != b = " + (a != b));
        System.out.println("a > b  = " + (a > b));
        System.out.println("a < b  = " + (a < b));
        System.out.println("a >= b = " + (a >= b));
        System.out.println("a <= b = " + (a <= b));

        System.out.println("\n--- Logicos ---");
        System.out.println("a > 10 and b < 10 = " + (a > 10 && b < 10));
        System.out.println("a > 10 and b > 10 = " + (a > 10 && b > 10));
        System.out.println("a < 10 or b < 10  = " + (a < 10 || b < 10));
        System.out.println("not (a > b)       = " + !(a > b));

        System.out.println("\n--- Atribuicao ---");
        int c = 10;
        System.out.println("c = 10  -> " + c);
        c += 5;
        System.out.println("c += 5  -> " + c);
        c -= 3;
        System.out.println("c -= 3  -> " + c);
        c *= 2;
        System.out.println("c *= 2  -> " + c);
        c /= 4;
        System.out.println("c /= 4  -> " + c);
        c %= 4;
        System.out.println("c %= 4  -> " + c);
        c++;
        System.out.println("c + 1   -> " + c);

        System.out.println("\n--- Precedencia ---");
        System.out.println("2 + 3 * 4              = " + (2 + 3 * 4));
        System.out.println("(2 + 3) * 4            = " + ((2 + 3) * 4));
        System.out.println("10 - 4 - 3             = " + (10 - 4 - 3));
        System.out.println("10 + 20 / 5 % 3        = " + (10 + 20 / 5 % 3));
        System.out.println("a + b > 20             = " + (a + b > 20));
        System.out.println("true || false && false = " + (true || false && false));
    }
}