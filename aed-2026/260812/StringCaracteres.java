import java.util.Scanner;

public class StringCaracteres {

    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int valor;
        System.out.print(mensagem);
        valor = entrada.nextInt();
        return valor;
    }

    public static void mostrarVetor(String[] v){
        int i;
        for(i=0; i < v.length; i++){
            System.out.print(v[i] + " ");
        }

        System.out.println();
    }

    public static int obterPosicao(String[] v, String valor, int posicao){


        for(int i = posicao; i<v.length; i++){
            if(v[i] == valor){
                return i;
            }
        }

        return -1;
    }


    public static void main(String[] args){
        String[] numeros = {"abacate", "abacate", "abacaxi", "abacaxi", "laranja", "banana", "abacate", "laranja", "banana"};

        mostrarVetor(numeros);

        String valor_buscar = "banana";
        int valor_posicao = obterPosicao(numeros, valor_buscar, 2);

        System.out.println(valor_posicao);
        

    }

}
