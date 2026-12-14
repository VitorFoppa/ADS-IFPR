import java.util.Scanner;

public class PosicaoCaractere {

        public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int valor;
        System.out.print(mensagem);
        valor = entrada.nextInt();
        return valor;
    }

    public static void mostrarVetor(char[] v){
        int i;
        for(i=0; i < v.length; i++){
            System.out.print(v[i] + " ");
        }

        System.out.println();
    }

    public static int obterPosicao(char[] v, char valor, int posicao){


        for(int i = posicao; i<v.length; i++){
            if(v[i] == valor){
                return i;
            }
        }

        return -1;
    }


    public static void main(String[] args){
        char[] numeros = {'a', 'b', 'c', 'd', 'c'};

        mostrarVetor(numeros);

        char valor_buscar = 'd';
        int valor_posicao = obterPosicao(numeros, valor_buscar, 2);

        System.out.println(valor_posicao);
        

    }
} 

