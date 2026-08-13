import java.util.Scanner;

public class CopiarTrechoVetor {
    
    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int valor;
        System.out.print(mensagem);
        valor = entrada.nextInt();
        return valor;
    }

    public static void subVetor (int[] v, int inicial, int ultimo){
        int i;

        if(inicial < 0){
            inicial = 0;
        }
        if(ultimo > v.length){
            ultimo = v.length;
        }
        
        for(i=inicial; i < (ultimo - 1); i++){
            System.out.print(v[i] + " ");
        }
    }

    public static void main(String[] args){
        int[] numeros = {5, 8, 4, 3, 2, 8, 2, 9, 3, 4, 9, 0 };
        int inicial; 
        int ultimo;

        inicial = lerInteiro("Digite o numero inicial: ");
        ultimo = lerInteiro("Digite o numero final: ");

        subVetor(numeros, inicial, ultimo);
    }
}
