import java.util.Scanner;

public class SequenciaDecrecente {
    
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

        while(x >= i){
            System.out.println(x);
            x = x-1;
        }
    }
}
