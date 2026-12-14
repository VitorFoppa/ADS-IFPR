import java.util.Arrays;

public class Funcoes {
    public static int total = 100;

    public static void saudacao(String nome) {
        System.out.println("Ola, " + nome);
    }

    public static int soma(int x, int y) {
        return x + y;
    }

    public static int maior(int a, int b) {
        if (a > b) {
            return a;
        } else {
            return b;
        }
    }

    public static void tentarAlterar(int n) {
        n = n * 2;
        System.out.println("Dentro: n = " + n);
    }

    public static void dobrarElementos(int[] v) {
        for (int i = 0; i < v.length; i++) {
            v[i] = v[i] * 2;
        }
    }

    public static void trocarReferencia(int[] v) {
        v = new int[]{99, 99, 99};
        System.out.println("Dentro: v = " + Arrays.toString(v));
    }

    public static void escopoLocal() {
        int total = 5;
        System.out.println("Local: total = " + total);
    }

    public static void escopoGlobal() {
        total++;
        System.out.println("Global alterada: total = " + total);
    }

    public static void main(String[] args) {
        System.out.println("--- Procedimento e funcao ---");
        saudacao("Ana");
        System.out.println("soma(3, 4) = " + soma(3, 4));
        System.out.println("maior(8, 5) = " + maior(8, 5));

        System.out.println("\n--- Parametro por valor (int) ---");
        int x = 10;
        System.out.println("Antes: x = " + x);
        tentarAlterar(x);
        System.out.println("Depois: x = " + x);

        System.out.println("\n--- Parametro por referencia (lista) ---");
        int[] numeros = {1, 2, 3};
        System.out.println("Antes: " + Arrays.toString(numeros));
        dobrarElementos(numeros);
        System.out.println("Depois de dobrar: " + Arrays.toString(numeros));
        trocarReferencia(numeros);
        System.out.println("Depois de trocar: " + Arrays.toString(numeros));

        System.out.println("\n--- Escopo de variaveis ---");
        System.out.println("Global antes: total = " + total);
        escopoLocal();
        System.out.println("Global depois do local: total = " + total);
        escopoGlobal();
        System.out.println("Global no final: total = " + total);
    }
}