import java.util.Scanner;

public class SomarVetor {

    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int valor;
        System.out.print(mensagem);
        valor = entrada.nextInt();
        return valor;
    }

    public static int somarVetor(int[] v){
        int soma = 0;
        int i;

        for(i=0; i<v.length; i++){
            soma = soma + i;
        }
        return soma;

    }

    public static void main(String[] args){
        int[] numeros;
        int i;
        int var_local;

        numeros = new int[10];

        for(i=0; i < numeros.length; i++){
            numeros[i] = 20+i;
        }

        System.out.println(somarVetor(numeros));
    }
}