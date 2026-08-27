public class MatrizIdentidade {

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

    public static int[][] obterMatrizIdentidade(int ordem){
        int[][] novaMatriz = new int[ordem][ordem];

        for (int i = 0; i < novaMatriz.length; i++) {
            for (int j = 0; j < novaMatriz[i].length; j++) {
                if(i == j){
                    novaMatriz[i][j] = 1;
                }   
            }
        }

        return novaMatriz;
    }

    public static void main(String[] args) {
        MostrarMatriz(obterMatrizIdentidade(5));
    }
    
}
