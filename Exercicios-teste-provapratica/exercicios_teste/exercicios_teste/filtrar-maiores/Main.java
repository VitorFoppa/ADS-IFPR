// ==SUBMIT==
// PROBLEM_ID=13
// LANG=java
// LIST_PROBLEM_ID=13
// ==SUBMIT==

import java.util.Scanner;

public class Main {

    public static int[] filtrarMaiores(int[] vetor, int valor) {
        int[] novoVetor;
        int quantidade = 0;
        int acumulador = 0;

        for(int i = 0; i<vetor.length; i++){
            if(vetor[i] > valor){
                quantidade++;
            }
        }

        novoVetor = new int[quantidade];

        for(int i = 0; i<vetor.length; i++){
            if(vetor[i] > valor){
                novoVetor[acumulador] = vetor[i];
                acumulador++; 
            }
        }
        return novoVetor;
    }

    public static void mostrarVetor(int[] vetor) {
        StringBuilder sb = new StringBuilder();
        sb.append('[');
        for (int i = 0; i < vetor.length; i++) {
            if (i > 0) {
                sb.append(',');
            }
            sb.append(vetor[i]);
        }
        sb.append(']');
        System.out.println(sb.toString());
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] vetor = new int[n];
        for (int i = 0; i < n; i++) {
            vetor[i] = sc.nextInt();
        }

        int valor = sc.nextInt();

        int[] resultado = filtrarMaiores(vetor, valor);

        mostrarVetor(resultado);
    }
}
