public class RegraMatematica {

    public static int[][] obterMatriz(int ordem){
        int[][] novaMatriz = new int[ordem][ordem];

        for (int i = 0; i < novaMatriz.length; i++) {
            for (int j = 0; j < novaMatriz[i].length; j++) {
                if(i == j){
                    novaMatriz[i][j] = (3*(i*i)-1);
                }   
                if(i > j){
                    novaMatriz[i][j] = (4*(i*i*i)+5*(j*j)+2);
                }   
                if(i < j){
                    novaMatriz[i][j] = (2*i+7*j+2);
                }  
            }
        }

        return novaMatriz;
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
        MostrarMatriz(obterMatriz(10));
    }
    
}
