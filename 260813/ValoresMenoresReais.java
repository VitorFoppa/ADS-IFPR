import java.util.Scanner;

public class ValoresMenoresReais {

    public static Scanner entrada = new Scanner(System.in);

    public static double lerInteiro(String mensagem){
        double valor;
        System.out.print(mensagem);
        valor = entrada.nextInt();
        return valor;
    }

    public static double[] Vetor(){
        double[] v = {1.3, 2.2, 3.7, 4.9, 5.1, 6.0, 7.3, 8.6, 9.2};
        return v;
    }

    public static void mostrarVetor(double[] v){
        int i;
        for(i=0; i < v.length; i++){
            System.out.print(v[i] + " ");
        }

        System.out.println();
    }

    public static double[] filtrarMaiores(double[] v, double numero){
        int acumulador = 0;
        for(int i = 0; i<v.length; i++){
            if(v[i] < numero){
                acumulador++;
            }
        }

        double[] novoVetor;
        novoVetor = new double[acumulador];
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
