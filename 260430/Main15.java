import java.util.Scanner;

public class Main15 {

    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int valor;
        System.out.print(mensagem);
        valor = entrada.nextInt();
        return valor;
    }
    
    public static void main(String[] args) {
        int i, x;
        
        x = lerInteiro("Valor inicial: ");
        i = lerInteiro("Valor final: ");

        while(x <= i){
            if(x % 2 == 0){
                System.out.println(x + " é par");
            }else{
                System.out.println(x + " é impar");
            }
            x = x+1;
        }
    }
}
