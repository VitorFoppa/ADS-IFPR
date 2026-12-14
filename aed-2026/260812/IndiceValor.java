import java.util.Scanner;

public class IndiceValor {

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

    public static int[] obterIndices(int[] v, int numero){
        int i, z = 0, y = 0;
        
        for(i=0; i < v.length; i++){
            if(v[i] == numero){
                z++;
            }
        }

        int[] novoVetor = new int[z];

        for(i=0; i < v.length; i++){
            if(v[i] == numero){
                novoVetor[y] = i;
                y++;
            }
        }

        return novoVetor;
    }

    public static void main(String[] args){
        int[] numeros = {5, 8, 4, 3, 2, 8, 2, 9, 3, 4, 9, 0 };
        int valor_buscar; 

        valor_buscar = lerInteiro("Digite o numero: ");

        mostrarVetor(obterIndices(numeros, valor_buscar));

    }
    
}
