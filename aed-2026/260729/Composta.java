import java.util.Scanner;

public class Composta {

    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int valor;
        System.out.print(mensagem);
        valor = entrada.nextInt();
        return valor;
    }

    public static void main(String args[]){

        int[] idades;
        int i;

        idades = new int[10];

        System.out.println(idades.length);

        System.out.println(idades[0]);
        System.out.println(idades[1]);
        System.out.println(idades[2]);

        for(i = 0; i<idades.length; i++){
            idades[i] = lerInteiro("Digite o valor: ");
        }

        for(i = 0; i<idades.length; i++){
            System.out.println(idades[i]);
        }
    }
    
}
