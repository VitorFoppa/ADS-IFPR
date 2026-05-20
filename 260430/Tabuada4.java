import java.util.Scanner;

public class Tabuada4 {

    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int valor;
        System.out.print(mensagem);
        valor = entrada.nextInt();
        return valor;
    }


    public static void main(String[] args) {
        int k, x, y, z;

        k = lerInteiro("Digite um numero: ");
        x = 1;
        y = k;

        while(x <= 20){
            z = y * x;
            System.out.println(k + " x " + x + " = " + z);
            x = x+1;
        }

    }
}
