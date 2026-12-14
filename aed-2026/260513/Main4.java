import java.util.Scanner;

public class Main4 {

    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int valor;
        System.out.print(mensagem);
        valor = entrada.nextInt();
        return valor;
    }

    public static void main(String[] args) {
        int x, i, z;
        
        x = 1;
        i = 0;
        z = 1;

        x = lerInteiro("Digite um numero: ");

        while(i<x){ 
            while(z < x){
                System.out.print(" * ");
                z++;
            }
            System.out.println(" * ");
            i++;
            z = 1;
        }
    }
}