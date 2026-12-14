import java.util.Scanner;

public class Ex06{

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

        //tratamento caso seja 1
        if(n == 1){
            System.out.println("*");
        }else{
            //encima
            for (int i = 1; i <= n; i++) {
                System.out.print("*");
            }

            //quebra da 1 linha
            System.out.println("");
            for (int i = 2; i < n; i++) {
                //canto esquerdo
                System.out.print("*");
                //laço de repetição do vazio
                for (int j = 2; j < n; j++) {
                    System.out.print(" ");
                }
                //canto direito e quebra de linha
                System.out.println("*");
            }

            //embaixo
            for (int i = 1; i <= n; i++) {
                System.out.print("*");
            }
        }
    }
}