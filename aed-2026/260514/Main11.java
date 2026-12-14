import java.util.Scanner;

public class Main11 {

    public static Scanner entrada = new Scanner(System.in);
 
    public static int LerInteiro(String mensagem){
        System.out.print(mensagem);
        return entrada.nextInt();
    }

    public static char LerCaractere(String mensagem){
        System.out.print(mensagem);
        return entrada.next().charAt(0);
    }

    public static void main(String[] args){

    }
}