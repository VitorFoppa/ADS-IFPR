public class Repeticao {
    public static void main(String[] args) {
        System.out.println("--- while (teste no inicio) ---");
        int i = 1;
        while (i <= 5) {
            System.out.println("i = " + i);
            i++;
        }

        System.out.println("\n--- do-while (teste no final) ---");
        int j = 10;
        do {
            System.out.println("j = " + j);
            j++;
        } while (j <= 5);

        System.out.println("\n--- for (com contador) ---");
        for (int k = 1; k <= 5; k++) {
            System.out.println("k = " + k);
        }

        System.out.println("\n--- for com passo 2 (decrescente) ---");
        for (int m = 10; m > 0; m -= 2) {
            System.out.println("m = " + m);
        }

        System.out.println("\n--- break e continue ---");
        for (int n = 1; n <= 10; n++) {
            if (n % 2 == 0) {
                continue;
            }
            if (n > 7) {
                break;
            }
            System.out.println("n = " + n);
        }

        System.out.println("\n--- Soma de 1 a 5 ---");
        int soma = 0;
        for (int p = 1; p <= 5; p++) {
            soma += p;
        }
        System.out.println("soma = " + soma);
    }
}