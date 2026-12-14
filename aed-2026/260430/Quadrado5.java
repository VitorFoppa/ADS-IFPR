import java.util.Scanner;

public class Quadrado5 {
    
    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int valor;
        System.out.print(mensagem);
        valor = entrada.nextInt();
        return valor;
    }
    
    public static void main(String[] args) {
        int x, i;
        x = lerInteiro("Valor inicial: ");
        
        i = 1;

        while(i <= x){
            System.out.println(Math.pow(i,2));
            i = i+1;
        }
    }
}
