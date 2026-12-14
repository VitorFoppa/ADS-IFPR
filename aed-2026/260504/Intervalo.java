import java.util.Scanner;

public class Intervalo {

    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int valor;
        System.out.print(mensagem);
        valor = entrada.nextInt();
        return valor;
    }

    public static void main(String[] args) {
        int i, x, z, n;

        i = 0;
        x = 0;
        z = 0;
        n = 0;

        x = lerInteiro("Digite o valor inicial: ");
        z = lerInteiro("Digite o valor final: ");

        n = z;

        if(z < x){
            n = x;
            x = z;
            
        }

        while(x <= n){
            i = i + x;
            x = x + 1;
        }
        System.out.println(i);
    }
}