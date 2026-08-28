public class NoveSete {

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

    public static int[][] obterMatrizBorda1(int ordem, int ordem2){
        int[][] novaMatriz = new int[ordem][ordem2];

        for(int i = 0; i<novaMatriz.length; i++){
            for (int j = 0; j < novaMatriz[i].length; j++) {
                novaMatriz[i][j] = 9;
            }
        }

        for (int i = 0; i < novaMatriz.length; i++) {
            for (int j = 0; j < novaMatriz[i].length; j++) {
                if(i == (novaMatriz.length - 1)){
                    novaMatriz[i][j] = 1;
                } 
                if(j == (novaMatriz[i].length - 1)){
                    novaMatriz[i][j] = 1;
                }     
                if(i == 0){
                    novaMatriz[i][j] = 1;
                } 
                if(j == 0){
                    novaMatriz[i][j] = 1;
                }   
            }
        }

        return novaMatriz;
    }

    public static void main(String[] args) {
        MostrarMatriz(obterMatrizBorda1(7, 7));
    }
    
}
