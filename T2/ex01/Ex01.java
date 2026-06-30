import java.util.Scanner;

public class Ex01{

    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int valor;
        System.out.print(mensagem);
        valor = entrada.nextInt();
        return valor;
    }

    public static void main(String[] args) {
        int n = 0;
        n = lerInteiro("Digite um numero: ");

        //laço de repetição das linhas
        for (int i = 0; i < n; i++) {
            //laço de repetição das colunas
            for (int j = 1; j < n; j++) {
                System.out.print("*");
            }
            System.out.println("*");
            
        }
    }
}