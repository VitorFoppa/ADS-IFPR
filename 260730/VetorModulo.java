import java.util.Scanner;

public class VetorModulo {
    
    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int valor;
        System.out.print(mensagem);
        valor = entrada.nextInt();
        return valor;
    }

    public static void main(String args[]){

        int n, k, i;

        n = lerInteiro("Digite um numero: ");
        k = lerInteiro("Digite um numero: ");

        int[] valores;
        valores = new int[n];

        for(i = 0; i<valores.length; i++){
            valores[i] = i%k;
        }

        for(i = 0; i<valores.length; i++){
            System.out.print((valores[i]%k) + " ");
        }
    }
}