import java.util.Scanner;

public class Turnos {
    
    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int valor;
        System.out.print(mensagem);
        valor = entrada.nextInt();
        return valor;
    }

    public static void main(String[] args) {
        int valor;

        valor = lerInteiro("Digite o Mes: ");

        if(valor < 6){
            System.out.println("Madrugada");
        }else if(valor < 12){
            System.out.println("Manhã");
        }else if(valor < 18){
            System.out.println("Tarde");
        }else if(valor < 24){
            System.out.println("Noite");
        }else{
            System.out.println("Hora invalida");
        }
    }
}