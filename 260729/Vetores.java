import java.util.Scanner;

public class Vetores {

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
        int tamanho;

        tamanho = lerInteiro("Digite o tamanho: ");

        idades = new int[tamanho];

        for(i = 0; i<idades.length; i++){
            idades[i] = lerInteiro("Digite o valor: ");
        }

        for(i = 0; i<idades.length; i++){
            System.out.println(idades[i]);
        }
    }
    
}
