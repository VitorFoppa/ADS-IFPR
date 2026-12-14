import java.util.Scanner;

public class Produto22 {

    public static Scanner entrada = new Scanner(System.in);

    public static String lerString(String mensagem){
        String frase;

        System.out.print(mensagem);
        frase = entrada.nextLine();

        return frase;
    }

    public static int lerInteiro(String mensagem){
        int frase;

        System.out.print(mensagem);
        frase = entrada.nextInt();

        return frase;
    }

    public static double lerDouble(String mensagem){
        double frase;

        System.out.print(mensagem);
        frase = entrada.nextDouble();

        return frase;
    }
    
    public static void main(String[] args) {
        //variaveis
        String produto;
        int codigo;
        double preco;

        //entradas
        produto = lerString("Digite o nome do produto: ");

        codigo = lerInteiro("Digite o codigo do produto: ");

        preco = lerDouble("Digite o preço do produto: ");

        //saida
        System.out.println("----- Ficha do Produto -----");
        System.out.printf("Nome: %s%n", produto);
        System.out.printf("Codigo: %s%n", codigo);
        System.out.printf("Preço: R$ %.2f%n", preco);
        System.out.println("----------------------------");

        entrada.close();
    }

}
