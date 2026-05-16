import java.util.Scanner;

public class Maior {
    
    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int valor;
        System.out.print(mensagem);
        valor = entrada.nextInt();
        return valor;
    }

    public static void main(String[] args) {
        int valor1;
        int valor2;

        valor1 = lerInteiro("Digite o valor: ");
        valor2 = lerInteiro("Digite o valor: ");

        if(valor1 < valor2){
            System.out.print(valor2);
        }else{
            System.out.print(valor1);
        }
    }
}
