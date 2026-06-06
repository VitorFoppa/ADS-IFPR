import java.util.Scanner;

public class NumerosImpares {

    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int valor;
        System.out.print(mensagem);
        valor = entrada.nextInt();
        return valor;
    }
    
    public static void main(String[] args) {
        
        int x = 0;
        x = lerInteiro("");

        if(x > 0 && x < 1001){
            for (int i = 0; i <= x; i++) {
                if(i%2 != 0){
                    System.out.println(i);
                }
            }
        }
    }
}
