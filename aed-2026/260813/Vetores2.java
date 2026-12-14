import java.util.Scanner;

public class Vetores2 {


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

    public static int[] alocarVetor (int x){
        int[] v;
        v = new int [x];
        return v;
    }

    public static void main(String[] args) {
        
        mostrarVetor(alocarVetor(lerInteiro("Digite um valor: ")));

    }
    
}
