public class PermutaMatriz {

    public static int[][] matriz(){
        int[][] X = {   {1, 2, 3, 4, 5}, 
                        {6, 7, 8, 9, 10}, 
                        {11, 12, 13, 14, 15}, 
                        {16, 17, 18, 19, 20} };

        int[][] Y = new int[4][5];

        for (int i = 0; i < X.length; i++) {
            for (int j = 0; j < X[i].length; j++) {
                Y[i][j] = X[i][j];
            }
        }

        for(int i=0; i < X.length; i++){
            Y[3][i] = X[1][i];
            Y[1][i] = X[3][i];
            
        }
        

        return Y;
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

    public static void main(String[] args){
        MostrarMatriz(matriz());
    }
    
}
