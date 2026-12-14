import java.util.Scanner;

public class PermutacaoLinhas {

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

    public static int[][] matrizPermutacaoLinhasInt(int[][] matriz, int x, int y){
        int[][] novaMatriz = new int[matriz.length][matriz[0].length];

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                novaMatriz[i][j] = matriz[i][j];
            }
        }

        for(int i=0; i < matriz[0].length; i++){
            novaMatriz[y][i] = matriz[x][i];
            novaMatriz[x][i] = matriz[y][i];
            
        }

        return novaMatriz;
    }

    public static double[][] matrizPermutacaoLinhasFloat(double[][] matriz, int x, int y){
        double[][] novaMatriz = new double[matriz.length][matriz[0].length];

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                novaMatriz[i][j] = matriz[i][j];
            }
        }

        for(int i=0; i < matriz[0].length; i++){
            novaMatriz[y][i] = matriz[x][i];
            novaMatriz[x][i] = matriz[y][i];
            
        }

        return novaMatriz;
    }

    public static void main(String[] args){
        int[][] matriz = {{1, 2, 3},
                        {4, 5, 6}};
        double[][] matrizDouble = {{1.1, 2.2, 3.3},
                        {4.4, 5.5, 6.6}};

        MostrarMatriz(matrizPermutacaoLinhasInt(matriz, lerInteiro("Digite um numero: "), lerInteiro("Digite um numero: ")));
        MostrarMatrizDouble(matrizPermutacaoLinhasFloat(matrizDouble, lerInteiro("Digite um numero: "), lerInteiro("Digite um numero: ")));

    } 
    
}
