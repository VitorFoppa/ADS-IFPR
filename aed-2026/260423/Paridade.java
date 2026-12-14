import java.util.Scanner;

public class Paridade{
    
    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int valor;
        System.out.print(mensagem);
        valor = entrada.nextInt();
        return valor;
    }

    public static void main(String[] args) {
        int valor;

        valor = lerInteiro("Digite o valor: ");

        if(valor == 0){
            System.out.println("Zero");
        }else if(valor > 0){
            if(valor % 2 == 0){
                System.out.println("Positivo par");
            }else{
                System.out.println("Positivo ímpar");
            }
        }else{
            if(valor % 2 == 0){
                System.out.println("Negativo par");
            }else{
                System.out.println("Negativo ímpar");
            }
        }
    }
}