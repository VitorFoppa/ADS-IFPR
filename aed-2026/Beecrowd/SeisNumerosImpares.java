import java.util.Scanner;

public class SeisNumerosImpares {
    
    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int valor;
        System.out.print(mensagem);
        valor = entrada.nextInt();
        return valor;
    }

    public static void main(String[] args) {
        
        int x = 0;
        int i = 0;

        x = lerInteiro("");

        while (i < 6) { 
            if(x%2 !=0){
                System.out.println(x);
                i++;
            }
            x++;
        }
    }
}
