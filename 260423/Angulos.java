import java.util.Scanner;

public class Angulos{
    
    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int valor;
        System.out.print(mensagem);
        valor = entrada.nextInt();
        return valor;
    }

    public static void main(String[] args) {
        int valor;

        valor = lerInteiro("Digite o angulo: ");

        if(valor < 90){
            System.out.println("Agudo");
        }else if(valor == 90){
            System.out.println("Reto");
        }else if(valor < 180){
            System.out.println("Obtuso");
        }else if(valor == 180){
            System.out.println("Raso");
        }else{
            System.out.println("Reflexo");
        }
    }
}