import java.util.Scanner;

public class Contagem {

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
        int tamanho = 5;
        int acumulador = 0;
        double media;
        int contador = 0;

        idades = new int[tamanho];

        for(i = 0; i<idades.length; i++){
            idades[i] = lerInteiro("Digite o valor: ");
            acumulador = acumulador + i;
        }

        media = acumulador / i;

        for(i = 0; i<idades.length; i++){
            if(media <= i){
                contador++;
            }
        }

        System.out.println(contador);

    }
}