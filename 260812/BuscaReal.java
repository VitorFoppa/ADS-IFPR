import java.util.Scanner;

public class BuscaReal{

    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int valor;
        System.out.print(mensagem);
        valor = entrada.nextInt();
        return valor;
    }

    public static void mostrarVetor(double[] v){
        int i;
        for(i=0; i < v.length; i++){
            System.out.print(v[i] + " ");
        }

        System.out.println();
    }

    public static double obterPosicao(double[] v, double valor, int posicao){


        for(int i = posicao; i<v.length; i++){
            if(v[i] == valor){
                return i;
            }
        }

        return -1;
    }


    public static void main(String[] args){
        double[] numeros = {5, 8, 4.3, 3, 2, 8, 2, 9.4, 3, 4, 9, 2 };

        mostrarVetor(numeros);

        double valor_buscar = 9.4;
        double valor_posicao = obterPosicao(numeros, valor_buscar, 5);

        System.out.println(valor_posicao);
        

    }
} 
