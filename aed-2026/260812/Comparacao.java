import java.util.Scanner;

public class Comparacao{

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

    public static boolean valoresIguais(int[] v, int[] z){

        if( v.length != z.length){
            return false;
        }

        for(int i = 0; i<v.length; i++){
            if(v[i] != z[i]){
                return false;
            }
        }

        return true;
    }


    public static void main(String[] args){
        int[] numeros = {5, 8, 4, 3, 2, 8, 2, 9, 3, 4, 9, 0 };
        int[] numeros2 = {5, 8, 4, 3, 2, 8, 2, 9, 3, 4, 9, 2 };

        System.out.println(valoresIguais(numeros, numeros2));
        

    }
}