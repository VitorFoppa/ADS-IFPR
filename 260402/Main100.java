import java.util.Scanner;

public class Main100 {
    
    public static Scanner entrada = new Scanner(System.in);

    public static String lerString(String mensagem){
        String frase;
        System.out.print(mensagem);
        frase = entrada.nextLine();
        return frase;
    }

    public static int lerInteiro(String mensagem){
        int valor_inteiro;
        System.out.print(mensagem);
        valor_inteiro = entrada.nextInt();
        return valor_inteiro;
    }

    public static double lerDouble(String mensagem){
        double valor_double;
        System.out.print(mensagem);
        valor_double = entrada.nextDouble();
        return valor_double;
    }
    public static void main(String[] args){

        //variaveis
        String nome;
        int codigo;
        double preco;

        //entradas
        nome = lerString("Digite o nome do produto: ");

        codigo = lerInteiro("Digite o codigo do produto: ");

        preco = lerDouble("Digite o valor do produto: ");

        //Saidas
        System.out.println("-----Ficha do Produto-----");
        System.out.println("Nome: "        + nome);
        System.out.println("Codigo: "      + codigo);
        System.out.printf("Preço: %.2f%n", preco);
        System.out.println("--------------------------");

        entrada.close();
    }
}
