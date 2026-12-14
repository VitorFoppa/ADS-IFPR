import java.util.Scanner;

public class FuncaoMatrizes{

    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int valor;
        System.out.print(mensagem);
        valor = entrada.nextInt();
        return valor;
    }

    public static void MostrarMatriz (int[][] matriz){
        for (int i = 0; i < matriz.length; i++) {
            System.out.print("[");
            for (int j = 0; j < matriz[i].length; j++) {
                if(j == (matriz[i].length)-1){
                    System.out.print(matriz[i][j] + "]");
                }else{
                    System.out.print(matriz[i][j] + " ");
                }
                
            }
            System.out.println();
            
        }

    }

    public static void MostrarMatrizDouble (double[][] matriz){
        for (int i = 0; i < matriz.length; i++) {
            System.out.print("[");
            for (int j = 0; j < matriz[i].length; j++) {
                if(j == (matriz[i].length)-1){
                    System.out.print(matriz[i][j] + "]");
                }else{
                    System.out.print(matriz[i][j] + " ");
                }
                
            }
            System.out.println();
            
        }

    }

    public static void MostrarMatrizBooll (boolean[][] matriz){
        for (int i = 0; i < matriz.length; i++) {
            System.out.print("[");
            for (int j = 0; j < matriz[i].length; j++) {
                if(j == (matriz[i].length)-1){
                    System.out.print(matriz[i][j] + "]");
                }else{
                    System.out.print(matriz[i][j] + " ");
                }
                
            }
            System.out.println();
            
        }

    }

    public static void MostrarMatrizString (String[][] matriz){
        for (int i = 0; i < matriz.length; i++) {
            System.out.print("[");
            for (int j = 0; j < matriz[i].length; j++) {
                if(j == (matriz[i].length)-1){
                    System.out.print(matriz[i][j] + "]");
                }else{
                    System.out.print(matriz[i][j] + " ");
                }
                
            }
            System.out.println();
            
        }

    }

    public static int[][] matrizInt(int ordem, int ordem2){
        int[][] novaMatriz = new int[ordem][ordem2];

        for (int i = 0; i < novaMatriz.length; i++) {
            for (int j = 0; j < novaMatriz[i].length; j++) {
                novaMatriz[i][j] = 0;
            }
        }

        return novaMatriz;
    }

    public static double[][] matrizDouble(int ordem, int ordem2){
        double[][] novaMatriz = new double[ordem][ordem2];

        for (int i = 0; i < novaMatriz.length; i++) {
            for (int j = 0; j < novaMatriz[i].length; j++) {
                novaMatriz[i][j] = 0;
            }
        }

        return novaMatriz;
    }

    public static boolean[][] matrizBoll(int ordem, int ordem2){
        boolean[][] novaMatriz = new boolean[ordem][ordem2];

        for (int i = 0; i < novaMatriz.length; i++) {
            for (int j = 0; j < novaMatriz[i].length; j++) {
                novaMatriz[i][j] = false;
            }
        }

        return novaMatriz;
    }

    public static String[][] matrizString(int ordem, int ordem2){
        String[][] novaMatriz = new String[ordem][ordem2];

        for (int i = 0; i < novaMatriz.length; i++) {
            for (int j = 0; j < novaMatriz[i].length; j++) {
                novaMatriz[i][j] = "";
            }
        }

        return novaMatriz;
    }

    public static void main(String[] args){

        MostrarMatriz(matrizInt(lerInteiro("Digite a quantidade de linhas: "), lerInteiro("Digite a quantidade de colunas: ")));
        MostrarMatrizDouble(matrizDouble(lerInteiro("Digite a quantidade de linhas: "), lerInteiro("Digite a quantidade de colunas: ")));
        MostrarMatrizBooll(matrizBoll(lerInteiro("Digite a quantidade de linhas: "), lerInteiro("Digite a quantidade de colunas: ")));
        MostrarMatrizString(matrizString(lerInteiro("Digite a quantidade de linhas: "), lerInteiro("Digite a quantidade de colunas: ")));

    }
}