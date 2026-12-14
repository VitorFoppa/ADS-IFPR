import java.util.Scanner;

public class TabuadaBee {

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

        if(x > 1 && x < 1001){
            for(int i=1; i<=10; i++){
                System.out.println(i + " x " + x + " = " + i*x);
            }
        }
    }
    
}
