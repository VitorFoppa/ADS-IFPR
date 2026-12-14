import java.util.Scanner;

public class Sequencia {

    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int valor;
        System.out.print(mensagem);
        valor = entrada.nextInt();
        return valor;
    }
    
    public static void main(String[] args) {
        int x, i;
        i = 1;
        
        x = lerInteiro("Valor inicial: ");

        while(i <= x){
            System.out.println(i);
            i = i+1;
        }
    }
}