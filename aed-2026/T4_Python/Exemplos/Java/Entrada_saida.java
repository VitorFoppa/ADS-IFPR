import java.util.Scanner;

public class Entrada_saida {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite seu nome: ");
        String nome = sc.nextLine();
        System.out.print("Digite sua idade: ");
        int idade = Integer.parseInt(sc.nextLine());
        System.out.print("Digite sua altura (m): ");
        double altura = Double.parseDouble(sc.nextLine());

        System.out.println("\n--- Dados lidos ---");
        System.out.printf("Nome (direita) : [%12s]%n", nome);
        System.out.printf("Nome (esquerda): [%-12s]%n", nome);
        System.out.printf("Idade (5 digitos): %05d%n", idade);
        System.out.printf("Altura: %.2f m%n", altura);
        System.out.printf("Altura em cm: %.1f cm%n", altura * 100);

        sc.close();
    }
}