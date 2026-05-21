import java.util.Scanner;

public class Cartesiano {
    
    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int valor;
        System.out.print(mensagem);
        valor = entrada.nextInt();
        return valor;
    }

    public static void main(String[] args) {
        int x, y;

        y = lerInteiro("Digite um numero: ");
        x = lerInteiro("Digite um numero: ");

        if(x > 0){
            if(y > 0){
                System.out.println("Primeiro");
            }else{
                System.out.println("Segundo");
            }
        }
        if(x < 0){
            if(y > 0){
                System.out.println("Quarto");
            }else{
                System.out.println("Terceiro");
            }
        }
    }
}
