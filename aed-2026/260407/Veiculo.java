import java.util.Scanner;

public class Veiculo {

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

    public static double lerDougle(String mensagem){
        double frase;

        System.out.print(mensagem);
        frase = entrada.nextDouble();

        return frase;
    }
    
    public static void main(String[] args) {
        
        //variaveis
        String placa;
        int ano;
        double valor;

        //entradas
        placa = lerString("Digite a placa do carro: ");

        ano = lerInteiro("Digite o ano do carro: ");

        valor = lerDougle("Digite o valor do carro: ");

        //saidas
        System.out.println("A placa do veiculo é: " + placa);
        System.out.println("O ano do veiculo é: " + ano);
        System.out.printf("O valor do veiculo é: %.2f%n", valor);

        entrada.close();
    }

}
