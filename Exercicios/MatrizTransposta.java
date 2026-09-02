public class MatrizTransposta {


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

    public static void MostrarMatrizBoolean (boolean[][] matriz){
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

    public static int[][] matrizTransporInt(int[][] matriz){
        int[][] novaMatriz = new int[matriz[0].length][matriz.length];

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[0].length; j++) {
                novaMatriz[j][i] = matriz[i][j];
            }   
        }
        return novaMatriz;
    }

    public static double[][] matrizTransporFloat(double[][] matriz){
        double[][] novaMatriz = new double[matriz[0].length][matriz.length];

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[0].length; j++) {
                novaMatriz[j][i] = matriz[i][j];
            }   
        }
        return novaMatriz;
    }

    public static boolean[][] matrizTransporBool(boolean[][] matriz){
        boolean[][] novaMatriz = new boolean[matriz[0].length][matriz.length];

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[0].length; j++) {
                novaMatriz[j][i] = matriz[i][j];
            }   
        }
        return novaMatriz;
    }

    public static void main(String[] args) {
        int[][] matriz = {{1, 2, 3},
                          {4, 5, 6}};
        double[][] matrizdouble = {{1.1, 2.2, 3.3},
                                   {4.4, 5.5, 6.6}};

        boolean[][] matrizboolean = {{true, true, true},
                          {false, false, false}};

        MostrarMatriz(matrizTransporInt(matriz));
        MostrarMatrizDouble(matrizTransporFloat(matrizdouble));
        MostrarMatrizBoolean(matrizTransporBool(matrizboolean));
    }
    
}
