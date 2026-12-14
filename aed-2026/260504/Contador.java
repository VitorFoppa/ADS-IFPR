import java.util.Scanner;

public class Contador {

    public static Scanner entrada = new Scanner(System.in);

    public static double lerInteiro(String mensagem){
        double valor;
        System.out.print(mensagem);
        valor = entrada.nextDouble();
        return valor;
    }

    public static void main(String[] args) {

        double i, x;

        i = 1;
        x = 0;
        x = lerInteiro("Digite um valor: ");

        while(i <= x){
            if(i % 2 == 0){
                System.out.println(i + " é par");
            }else{
                System.out.println(i + " é impar");
            }
            i = i + 1;
        }

    }
}