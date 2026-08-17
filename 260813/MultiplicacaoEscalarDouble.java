import java.util.Scanner;

public class MultiplicacaoEscalarDouble {

    public static Scanner entrada = new Scanner(System.in);

    public static double lerInteiro(String mensagem){
        double valor;
        System.out.print(mensagem);
        valor = entrada.nextDouble();
        return valor;
    }

    public static void mostrarVetor(double[] v){
        int i;
        for(i=0; i < v.length; i++){
            System.out.print(v[i] + " ");
        }

        System.out.println();
    }

    public static double[] Vetor(){
        double[] v = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        return v;
    }

    public static double[] adicionar(double[] v, double numero){
        double[] z;
        z = new double[v.length];
        for(int i = 0; i<v.length; i++){
            z[i] = v[i] * numero;
        }
        return z;
    }

    public static void main(String[] args) {
        mostrarVetor(adicionar(Vetor(), lerInteiro("Digite um numero: ")));
    }
    
}
