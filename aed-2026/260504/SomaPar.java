import java.util.Scanner;

public class SomaPar {

    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int valor;
        System.out.print(mensagem);
        valor = entrada.nextInt();
        return valor;
    }

    public static void main(String[] args) {
        int x, i, z;

        x = 1;
        i = 1;
        z = 0;

        x = lerInteiro("Digite o valor inicial: ");
        i = lerInteiro("Digite o valor final; ");

        while(x <= i){
            if(x % 2 == 0){
                z = z + x;
            }
            x = x + 1;
        }
        System.out.println(z);
    }
}