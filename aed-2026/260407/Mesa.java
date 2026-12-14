import java.util.Scanner;

public class Mesa {

    public static Scanner entrada = new Scanner(System.in);

    public static String lerString(String mensagem){
        String frase;

        System.out.print(mensagem);
        frase = entrada.nextLine();

        return frase;
    }

    public static double lerDouble(String mensagem){
        double inteiro;

        System.out.print(mensagem);
        inteiro = entrada.nextDouble();

        return inteiro;
    }
    
    public static void main(String[] args){

        //variaveis
        String Objeto;
        double largura;
        double altura;
        double profundidade;

        //entradas
        Objeto = lerString("Nome do objeto: ");

        largura = lerDouble("Largura do objeto: ");

        altura = lerDouble("Altura do Objeto: ");

        profundidade = lerDouble("Profundidade do objeto: ");

        //saidas
        System.out.println("Objeto: " + Objeto);
        System.out.printf("Largura: %.2f%n", largura, "m");
        System.out.printf("Altura: %.2f%n", altura, "m");
        System.out.printf("Profundidade: %.2f%n", profundidade, "m");

        entrada.close();
    }
}
