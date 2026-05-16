import java.util.Scanner;

public class vogal {
    
    public static Scanner entrada = new Scanner(System.in);

    public static char lerCaractere(String mensagem){
        char valor_caractere;
        System.out.print(mensagem);
        valor_caractere = entrada.next().charAt(0);
        return valor_caractere;
    }

    public static void main(String[] args){
        char operador;

        operador = lerCaractere("letra: ");

        switch(operador){

            case 'a':
            case 'e':
            case 'i':
            case 'o':
            case 'u':
                System.out.printf("Vogal");
                break;
            default:
                System.out.println("Consoante");
        }
        
        
    }
}
