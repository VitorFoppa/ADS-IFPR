import java.util.Scanner;

public class Tabuada {

    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int valor;
        System.out.print(mensagem);
        valor = entrada.nextInt();
        return valor;
    }

    public static void main(String[] args) {
        int x,  i;

        x = lerInteiro("Digite um numero: ");

        for(i=1; i<= 10; i++){
            System.out.println(x + " x " + i + " = " + x*i);
        }
    }
}