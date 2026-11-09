public class Erros {

    static class SaldoInsuficiente extends Exception {
        public SaldoInsuficiente(String mensagem) {
            super(mensagem);
        }
    }

    public static int dividir(int a, int b) {
        return a / b;
    }

    public static int dividirCodigo(int a, int b) {
        if (b == 0) {
            return -1;
        }
        return a / b;
    }

    public static int sacar(int saldo, int valor) throws SaldoInsuficiente {
        if (valor > saldo) {
            throw new SaldoInsuficiente("saldo insuficiente");
        }
        return saldo - valor;
    }

    public static void main(String[] args) {
        System.out.println("--- Sem tratamento (o programa pararia) ---");
        System.out.println("dividir(10, 2) = " + dividir(10, 2));
        System.out.println("dividir(10, 0) geraria um erro e o programa terminaria");

        System.out.println("\n--- try / except ---");
        try {
            System.out.println("resultado = " + dividir(10, 0));
        } catch (ArithmeticException e) {
            System.out.println("erro: divisao por zero");
        }
        System.out.println("o programa continua");

        System.out.println("\n--- Conversao de texto para numero ---");
        try {
            int n = Integer.parseInt("abc");
            System.out.println("n = " + n);
        } catch (NumberFormatException e) {
            System.out.println("erro: texto invalido para inteiro");
        }

        System.out.println("\n--- Indice fora dos limites ---");
        int[] v = {1, 2, 3};
        try {
            System.out.println(v[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("erro: indice fora dos limites");
        }

        System.out.println("\n--- Varios tipos de erro ---");
        String[] entradas = {"10", "0", "x"};
        for (String e : entradas) {
            try {
                int r = 100 / Integer.parseInt(e);
                System.out.println("100 / " + e + " = " + r);
            } catch (ArithmeticException ex) {
                System.out.println("erro com " + e + " : divisao por zero");
            } catch (NumberFormatException ex) {
                System.out.println("erro com " + e + " : nao e numero");
            }
        }

        System.out.println("\n--- finally ---");
        try {
            System.out.println("tentando");
            int x = 1 / 0;
        } catch (ArithmeticException e) {
            System.out.println("erro capturado");
        } finally {
            System.out.println("finally sempre executa");
        }

        System.out.println("\n--- else (sem erro) ---");
        try {
            int r = dividir(8, 2);
            System.out.println("sem erros, r = " + r);
        } catch (ArithmeticException e) {
            System.out.println("erro");
        }

        System.out.println("\n--- Lancando um erro (raise / throw) ---");
        try {
            int saldo = sacar(100, 30);
            System.out.println("saldo apos saque = " + saldo);
            saldo = sacar(saldo, 500);
            System.out.println("saldo apos saque = " + saldo);
        } catch (SaldoInsuficiente e) {
            System.out.println("erro: " + e.getMessage());
        }

        System.out.println("\n--- Codigo de retorno ---");
        int[] divisores = {2, 0};
        for (int b : divisores) {
            int r = dividirCodigo(10, b);
            if (r == -1) {
                System.out.println("10 / " + b + " = falhou (codigo -1)");
            } else {
                System.out.println("10 / " + b + " = " + r);
            }
        }
    }
}