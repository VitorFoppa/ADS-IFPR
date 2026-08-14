import java.util.Scanner;

public class CopiarTrechoVetor {

    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int valor;
        System.out.print(mensagem);
        valor = entrada.nextInt();
        return valor;
    }

    public static int[] alocarVetor (){
        int[] v = {10, 11, 12, 13, 14 ,15};
        return v;
    }

    public static void subVetor (int[] v, int inicial, int ultimo){
        int i;

        if(inicial < 0){
            inicial = 0;
        }
        if(ultimo > v.length){
            ultimo = v.length;
        }
        
        for(i=inicial; i < (ultimo); i++){
            System.out.print(v[i] + " ");
        }
    }

    public static void main(String[] args) {

        int inicial; 
        int ultimo;

        inicial = lerInteiro("Digite o numero inicial: ");
        ultimo = lerInteiro("Digite o numero final: ");

        subVetor(alocarVetor(), inicial, ultimo);
        
    }
    
}
