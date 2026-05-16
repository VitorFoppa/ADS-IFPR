import java.util.Scanner;

public class Siete {

    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int valor;
        System.out.print(mensagem);
        valor = entrada.nextInt();
        return valor;
    }

    public static void main(String[] args) {
        int x;

        x = 0;

        x = lerInteiro("Digite um valor: ");

        while(x <= 1000){
            if(x % 7 == 0){
                System.out.println(x + " é multiplo de 7");
            }else{
                System.out.println(x + " não é multiplo de 7");
            }
            x = lerInteiro("Digite um valor: ");
        }
    }
}