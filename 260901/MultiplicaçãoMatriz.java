public class MultiplicaçãoMatriz {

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

    public static int[][] somarMatrizes(int[][] a, int[][] b){
        int[][] c = new int[a.length][a[0].length];
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a.length; j++) {
                c[i][j] = a[i][j] + b[i][j];
            }
        }

        return c;
    }

    public static int[][] multiplicarMatrizPorEscalar(int[][] a, int x){
        int[][] c = new int[a.length][a[0].length];
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a.length; j++) {
                c[i][j] = a[i][j] * x;
            }
        }

        return c;
    }

    public static int[][] multiplicarMatrizes(int[][] a, int[][] b){
        int soma = 0;
        int[][] c = new int[a.length][b[0].length];
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < b[0].length; j++) {
                soma = 0;

                for( int k = 0; k < a[0].length; k++){
                    soma = soma + (a[i][k] * b[k][j]);
                }
                c[i][j] = soma;
                
            }
        }

        return c;
    }

    public static void main(String[] args){
        int[][] a = {{1, 2}, {3, 4}};
        int[][] b = {{5, 6}, {7, 8}};

        int[][] c = {{1, 2}, {3, 4}, {5, 6}};
        int[][] d = {{5, 6, 7}, {8, 9, 10}};

        MostrarMatriz(somarMatrizes(a, b));
        MostrarMatriz(multiplicarMatrizPorEscalar(a, 3));
        MostrarMatriz(multiplicarMatrizes(c  , d));
    }
    
}
