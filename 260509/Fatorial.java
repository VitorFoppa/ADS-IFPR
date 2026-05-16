import java.util.Scanner;

public class Fatorial {

    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int valor;
        System.out.print(mensagem);
        valor = entrada.nextInt();
        return valor;
    }

    public static void main(String[] args) {
        int i, n, acumulador;


        acumulador = 1;
        n = lerInteiro("Digite 1 numero: ");

        for(i=1; i<=n; i++){
            acumulador = acumulador * i;
        }
        System.out.println(acumulador);
    }
}