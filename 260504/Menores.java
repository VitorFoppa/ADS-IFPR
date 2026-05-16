import java.util.Scanner;

public class Menores {

    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int valor;
        System.out.print(mensagem);
        valor = entrada.nextInt();
        return valor;
    }

    public static void main(String[] args) {
        int x, i;
        
        x = 1;
        i = 1;

        x = lerInteiro("Digite um numero: ");

        while(i < x){
            if(x % i == 0){
                System.out.println(i);
            }
            i = i + 1;
        }
    }
}