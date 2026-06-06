import java.util.Scanner;

public class Intevalo2 {
    
    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int valor;
        System.out.print(mensagem);
        valor = entrada.nextInt();
        return valor;
    }

    public static void main(String[] args) {

        int dentro = 0;
        int fora = 0;
        int n = lerInteiro("");

        for (int i = 0; i < n; i++) {
            int x = lerInteiro("");

            if (x >= 10 && x <= 20) {
                dentro++;
            } else {
                fora++;
            }
        }

        System.out.println(dentro + " in");
        System.out.println(fora + " out");
    }
}
