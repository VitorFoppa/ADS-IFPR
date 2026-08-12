import java.util.Scanner;

//Parâmetros de variaveis. Por valor e por referência.

public class FuncaoVetor{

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

    public static void alterarVetor (int[] v){ //por referencia
        System.out.println(v);
        v[5] = 0;
    }

    public static void alterarVariavellocal (int x){ //por valor
        x = 100;
    }
    
    public static int somarVetor(int[] v){
        int soma = 0;
        int i;

        for(i=0; i<v.length; i++){
            soma = soma + i;
        }
        return soma;

    }

    public static void definirValor(int[] v, int valor){
        int i;
        for(i=0; i < v.length; i++){
            v[i] = valor;
        }

    }

    public static void main(String[] args){
        int[] numeros;
        int i;
        int var_local;

        numeros = new int[10];

        for(i=0; i < numeros.length; i++){
            numeros[i] = 20+i;
        }

        System.out.println(numeros);
        mostrarVetor(numeros);
        alterarVetor(numeros);
        mostrarVetor(numeros);

        var_local = 50;

        System.out.println(var_local);
        alterarVariavellocal(var_local);
        System.out.println(var_local);

        mostrarVetor(numeros);

        System.out.println(somarVetor(numeros));

        definirValor(numeros, 47);
        mostrarVetor(numeros);
    }
}