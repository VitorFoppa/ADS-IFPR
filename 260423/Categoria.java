import java.util.Scanner;

public class Categoria {
    
    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int valor;
        System.out.print(mensagem);
        valor = entrada.nextInt();
        return valor;
    }

    public static void main(String[] args) {
        int valor;

        valor = lerInteiro("Digite o codigo: ");

        switch(valor){
            case 1:
                System.out.println("Alimentício");
                break;
            case 2:
                System.out.println("Eletrônico");
                break;
            case 3:
                System.out.println("Vestuário");
                break;
            case 4:
                System.out.println("Farmacêutico");
                break;
            default:
                System.out.println("Outro");
        }
    }

}
