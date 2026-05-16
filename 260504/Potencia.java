import java.util.Scanner;

public class Potencia{

    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int valor;
        System.out.print(mensagem);
        valor = entrada.nextInt();
        return valor;
    }

    public static void main(String[] args) {
        int i, x;

        i = 0;
        x = 0;
        x = lerInteiro("Digite um valor: ");

        while(i <= x){
            System.out.println(Math.pow(2,i));
            i = i + 1;
        }
    }
}