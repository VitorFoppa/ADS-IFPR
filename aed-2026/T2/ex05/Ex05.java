import java.util.Scanner;

public class Ex05{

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
        for (int i = 1; i <= n; i++) {
            //laço de repetição de adicionar 1 por linha
            for (int j = 1; j <= i; j++) {
                //adicionado "" para dar espaço entre os numeros
                System.out.print(j + " ");
            }
            //usado para quebrar linhas
            System.out.println(" ");
            
        }
    }
}
