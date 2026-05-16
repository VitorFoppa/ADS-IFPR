import java.util.Scanner;

public class Ordinais {
    
    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int valor;
        System.out.print(mensagem);
        valor = entrada.nextInt();
        return valor;
    }

    public static void main(String[] args) {
        int valor;

        valor = lerInteiro("Insira um numero de 1 a 10: ");

        switch(valor){
            case 1:
                System.out.println("Primeiro");
                break;
            case 2:
                System.out.println("Segundo");
                break;
            case 3:
                System.out.println("Terceiro");
                break;
            case 4:
                System.out.println("Quarto");
                break;
            case 5:
                System.out.println("Quinto");
                break;
            case 6:
                System.out.println("Sexto");
                break;
            case 7:
                System.out.println("Setimo");
                break;
            case 8:
                System.out.println("Oitavo");
                break;
            case 9:
                System.out.println("Nono");
                break;
            case 10:
                System.out.println("Decimo");
                break;
            default:
                System.out.println("Numero incorreto");
                break;
        }
    }
}