import java.util.ArrayList;
import java.util.Arrays;

public class Vetores {
    public static void main(String[] args) {
        int[] notas = {7, 8, 5, 10, 6};
        int[] zeros = new int[4];
        int[] vazio = new int[0];

        System.out.println("--- Declaracao e inicializacao ---");
        System.out.println("notas = " + Arrays.toString(notas));
        System.out.println("zeros = " + Arrays.toString(zeros));
        System.out.println("vazio = " + Arrays.toString(vazio));

        System.out.println("\n--- Tamanho ---");
        System.out.println("tamanho de notas = " + notas.length);
        System.out.println("tamanho de vazio = " + vazio.length);

        System.out.println("\n--- Acesso por indice ---");
        System.out.println("primeiro = " + notas[0]);
        System.out.println("terceiro = " + notas[2]);
        System.out.println("ultimo = " + notas[notas.length - 1]);
        notas[1] = 9;
        System.out.println("apos notas[1] = 9: " + Arrays.toString(notas));

        System.out.println("\n--- Percurso com indice (for) ---");
        for (int i = 0; i < notas.length; i++) {
            System.out.println("notas[" + i + "] = " + notas[i]);
        }

        System.out.println("\n--- Percurso direto (for each) ---");
        for (int n : notas) {
            System.out.print(n + " ");
        }
        System.out.println();

        System.out.println("\n--- Soma, maior e media ---");
        int soma = 0;
        int maior = notas[0];
        for (int n : notas) {
            soma += n;
            if (n > maior) {
                maior = n;
            }
        }
        System.out.println("soma = " + soma);
        System.out.println("maior = " + maior);
        System.out.println("media = " + ((double) soma / notas.length));

        System.out.println("\n--- Indice fora dos limites ---");
        int indice = 5;
        if (indice >= 0 && indice < notas.length) {
            System.out.println("valor = " + notas[indice]);
        } else {
            System.out.println("indice " + indice + " invalido (tamanho " + notas.length + ")");
        }

        System.out.println("\n--- Tamanho fixo ---");
        int[] fixo = {10, 20, 30};
        System.out.println("fixo = " + Arrays.toString(fixo) + " tamanho = " + fixo.length);
        int[] ampliado = Arrays.copyOf(fixo, 4);
        System.out.println("ampliado = " + Arrays.toString(ampliado) + " tamanho = " + ampliado.length);
        System.out.println("fixo continua = " + Arrays.toString(fixo));

        System.out.println("\n--- Tamanho dinamico ---");
        ArrayList<Integer> lista = new ArrayList<>();
        lista.add(1);
        lista.add(2);
        lista.add(3);
        System.out.println("lista = " + lista + " tamanho = " + lista.size());
        lista.add(4);
        System.out.println("apos append(4): " + lista + " tamanho = " + lista.size());
        lista.remove(Integer.valueOf(2));
        System.out.println("apos remove(2): " + lista + " tamanho = " + lista.size());
        lista.add(0, 0);
        System.out.println("apos insert(0, 0): " + lista + " tamanho = " + lista.size());
    }
}