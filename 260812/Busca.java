import java.util.Scanner;

public class Busca{

    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int valor;
        System.out.print(mensagem);
        valor = entrada.nextInt();
        return valor;
    }

    public static void mostrarVetor(int[] v){
        int i;
        for(i=0; i < v.length; i++){
            System.out.print(v[i] + " ");
        }

        System.out.println();
    }

    public static int obterPosicao(int[] v, int valor, int posicao){


        for(int i = posicao; i<v.length; i++){
            if(v[i] == valor){
                return i;
            }
        }

        return -1;
    }


    public static void main(String[] args){
        int[] numeros = {5, 8, 4, 3, 2, 8, 2, 9, 3, 4, 9, 2 };

        mostrarVetor(numeros);

        int valor_buscar = 2;
        int valor_posicao = obterPosicao(numeros, valor_buscar, 5);

        System.out.println(valor_posicao);
        

    }
}