import java.util.Scanner;

public class Divisiveis{

    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int valor;
        System.out.print(mensagem);
        valor = entrada.nextInt();
        return valor;
    }

    public static void main(String[] args) {

        int i, z, x;

        i = 1;
        z = 100;
        x = 0;
        x = lerInteiro("Digite um numero: ");

        while(i <= z){
                if(i % x == 0){
                    System.out.println(i);
                }
            i = i + 1;
        }
    }
}