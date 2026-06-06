import java.util.Scanner;

public class QuadradoPar {

    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int valor;
        System.out.print(mensagem);
        valor = entrada.nextInt();
        return valor;
    }

    public static void main(String[] args) {

        int x = lerInteiro("");
        int i = 1;

        if(x < 2001){
            while(i <= x){
                if(i%2 == 0){
                    System.out.printf(i + "^2 = %.0f", Math.pow(i, 2));
                    System.out.println();
                }
                i++;
            }
        }
    }
    
}
