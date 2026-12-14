import java.util.Scanner;

public class ContagemParImpar {

    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int valor;
        System.out.print(mensagem);
        valor = entrada.nextInt();
        return valor;
    }

    public static void main(String args[]){

        int[] valores;
        int i;
        int tamanho;

        tamanho = lerInteiro("Digite o tamanho: ");

        valores = new int[tamanho];

        for(i = 0; i<valores.length; i++){
            valores[i] = lerInteiro("Digite o valor: ");
        }

        System.out.println("Pares");
        for(i = 0; i<valores.length; i++){
            if(valores[i] % 2 == 0){
                System.out.print(valores[i] + " ");
            }
        }
        System.out.println();

        System.out.println("Impares");
        for(i = 0; i<valores.length; i++){
            if(valores[i] % 2 != 0){
                System.out.print(valores[i] + " ");
            }
        }
    }
}