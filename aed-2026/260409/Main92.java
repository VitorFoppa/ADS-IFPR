import java.util.Scanner;

public class Main92 {

    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int frase;
        System.out.print(mensagem);
        frase = entrada.nextInt();
        return frase;
    }

    public static void main(String[] args) {
        int valor;
        valor = lerInteiro("Digite um numero: ");

        System.out.println("Valor digtiado: " + valor);

        if(valor % 2 == 0){
            System.out.println(valor + " é par");
        }
        else{
            System.out.println(valor + " é impar");
        }
        
    }
}
