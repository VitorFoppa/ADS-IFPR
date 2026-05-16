import java.util.Scanner;

public class Estacao {
    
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

        switch(valor){
            case 12:
            case 1:
            case 2:
                System.out.println("Verão");
                break;
            case 3:
            case 4:
            case 5:
                System.out.println("Outono");
                break;
            case 6:
            case 7:
            case 8:
                System.out.println("Inverno");
                break;
            case 9:
            case 10:
            case 11:
                System.out.println("Primavera");
                break;
            default:
                System.out.println("Mes não identificado");
        }
    }

}
