import java.util.Scanner;

public class Imposto {
    
    public static Scanner entrada = new Scanner(System.in);

    public static double lerInteiro(String mensagem){
        double valor;
        System.out.print(mensagem);
        valor = entrada.nextDouble();
        return valor;
    }

    public static void main(String[] args) {
        double valor;

        valor = lerInteiro("Digite o salario: ");

        if(valor < 2259.01){
            System.out.println("Isento");
        }else if(valor < 2826.66){
            System.out.println("7,5%");
        }else if(valor < 3751.06){
            System.out.println("15%");
        }else if(valor < 4664.69){
            System.out.println("22,5%");
        }else{
            System.out.println("27,5%");
        }
    }
}