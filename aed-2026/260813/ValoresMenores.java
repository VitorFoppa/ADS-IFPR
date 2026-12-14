import java.util.Scanner;

public class ValoresMenores {

    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int valor;
        System.out.print(mensagem);
        valor = entrada.nextInt();
        return valor;
    }

    public static int[] Vetor(){
        int[] v = {1, 2, 3, 4, 5, 6, 7, 8, 9};
        return v;
    }

    public static void mostrarVetor(int[] v){
        int i;
        for(i=0; i < v.length; i++){
            System.out.print(v[i] + " ");
        }

        System.out.println();
    }

    public static int[] filtrarMaiores(int[] v, int numero){
        int acumulador = 0;
        for(int i = 0; i<v.length; i++){
            if(v[i] < numero){
                acumulador++;
            }
        }

        int[] novoVetor;
        novoVetor = new int[acumulador];
        int idx = 0;

        for(int z = 0; z<v.length; z++){
            if(v[z] < numero){
                novoVetor[idx] = v[z];
                idx++;
            }
        }
        return novoVetor;
    }

    public static void main(String[] args){
        mostrarVetor(filtrarMaiores(Vetor(), lerInteiro("Digite um numero: ")));
    }
    
}
