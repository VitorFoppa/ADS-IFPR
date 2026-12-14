import java.util.Scanner;

public class MascaraComValor {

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

    public static int[] Vetor(){
        int[] v = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        return v;
    }
    
    public static boolean[] mascara(){
        boolean[] v = {true, false, true, false, true, false, false, false, false, true};
        return v;
    }

    public static int[] aplicarMascara(int[] v, boolean[] mascara, int numero){

        int[] novoVetor;
        novoVetor = new int[v.length];

        for(int i = 0; i<v.length; i++){
            if(mascara[i] == true){
                novoVetor[i] = 0;
            }else{
                novoVetor[i] = v[i];
            }
        }

        return novoVetor;
    }

    public static void main(String[] args){

        mostrarVetor(aplicarMascara(Vetor(), mascara(), lerInteiro("Digite um numero: ")));
    }
    
}
