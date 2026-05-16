import java.util.Scanner;

public class Nivel {
    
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
                System.out.println("Administrador");
                break;
            case 2:
                System.out.println("Usuário comum");
                break;
            case 3:
                System.out.println("Convidado");
                break;
            default:
                System.out.println("Não reconhecido");
        }
    }

}
