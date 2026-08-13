import java.util.Scanner;

public class LerInteiros {

    public static Scanner entrada = new Scanner(System.in);

    //LerInteiro

    public static int lerInteiro(String mensagem){
        int valor;
        System.out.print(mensagem);
        valor = entrada.nextInt();
        return valor;
    }
    
    public static void mostrarVetorInteiro(int[] v){
        int i;
        for(i=0; i < v.length; i++){
            System.out.print(v[i] + " ");
        }

        System.out.println();
    }

    public static int[] lerInteiros(int n){
        int[] vetor;
        vetor = new int[n];
        for(int i=0; i < n; i++){
            vetor[i] = lerInteiro("Digite um valor: ");
        }
        return vetor;
    }

    //LerDouble

    public static double lerReal(String mensagem){
        double valor;
        System.out.print(mensagem);
        valor = entrada.nextDouble();
        return valor;
    }
    
    public static void mostrarVetorReal(double[] v){
        int i;
        for(i=0; i < v.length; i++){
            System.out.print(v[i] + " ");
        }

        System.out.println();
    }

    public static double[] lerReais(int n){
        double[] vetor;
        vetor = new double[n];
        for(int i=0; i < n; i++){
            vetor[i] = lerReal("Digite um valor: ");
        }
        return vetor;
    }


    //lerCaracteres

    public static char lerCaractere(String mensagem){
        char valor;
        System.out.print(mensagem);
        valor = entrada.next().charAt(0);
        return valor;
    }
    
    public static void mostrarVetorCaractere(char[] v){
        int i;
        for(i=0; i < v.length; i++){
            System.out.print(v[i] + " ");
        }

        System.out.println();
    }

    public static char[] lerCaracteres(int n){
        char[] vetor;
        vetor = new char[n];
        for(int i=0; i < n; i++){
            vetor[i] = lerCaractere("Digite um valor: ");
        }
        return vetor;
    }

    //lerString

    public static String lerString(String mensagem){
        String valor;
        System.out.print(mensagem);
        valor = entrada.next();
        return valor;
    }
    
    public static void mostrarVetorString(String[] v){
        int i;
        for(i=0; i < v.length; i++){
            System.out.print(v[i] + " ");
        }

        System.out.println();
    }

    public static String[] lerStrings(int n){
        String[] vetor;
        vetor = new String[n];
        for(int i=0; i < n; i++){
            vetor[i] = lerString("Digite um valor: ");
        }
        return vetor;
    }

    public static void main(String[] args){
        mostrarVetorInteiro(lerInteiros(lerInteiro("Digite o tamanho do vetor: ")));
        mostrarVetorReal(lerReais(lerInteiro("Digite o tamanho do vetor: ")));
        mostrarVetorCaractere(lerCaracteres(lerInteiro("Digite o tamanho do vetor: ")));
        mostrarVetorString(lerStrings(lerInteiro("Digite o tamanho do vetor: ")));
    }

}
