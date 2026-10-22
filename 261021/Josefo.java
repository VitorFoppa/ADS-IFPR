
import java.util.Scanner;
import java.util.LinkedList;

public class Josefo {

    public static Scanner entrada = new Scanner(System.in);

    public static LinkedList<Integer> lista = new LinkedList<>();

    // Lê um número inteiro
    public static int lerInteiro(String mensagem) {
        System.out.print(mensagem);
        return entrada.nextInt();
    }

    // Adiciona uma pessoa à lista
    public static void adicionar(LinkedList<Integer> lista, int numero) {
        lista.add(numero);
    }

    // Executa o problema de Josefo
    public static void josefo(int k) {

        int indice = 0;

        System.out.print("Ordem das eliminacoes: ");

        // Elimina pessoas até restar apenas uma
        while (lista.size() > 1) {

            // Calcula o índice da pessoa eliminada
            indice = (indice + k - 1) % lista.size();

            // Remove e guarda a pessoa eliminada
            int eliminada = lista.remove(indice);

            System.out.print(eliminada + " ");
        }

        // A última pessoa da lista é a sobrevivente
        System.out.println("\nSobrevivente: " + lista.getFirst());
    }

    public static void main(String[] args) {

        int n = lerInteiro("Digite a quantidade de pessoas (n): ");
        int k = lerInteiro("Digite o intervalo de eliminacao (k): ");

        // Valida as entradas
        if (n <= 0 || k <= 0) {
            System.out.println("n e k devem ser maiores que zero.");
            entrada.close();
            return;
        }

        // Preenche a lista com as pessoas de 1 até n
        for (int i = 1; i <= n; i++) {
            adicionar(lista, i);
        }

        // Executa as eliminações
        josefo(k);

        entrada.close();
    }
}
