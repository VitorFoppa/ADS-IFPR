public class MultiplicacaoMatriz {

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

    public static void preencherCrescente (int[][] matriz, int valor){
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                matriz[i][j] = valor;
                valor++;
                
            }
            
        }
    }

    public static void multiplicacao (int[][] matriz, int valor){
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                matriz[i][j] = matriz[i][j] * valor;              
            }
            
        }
    }

    public static void main(String[] args){
        int[][] t;
        t = new int[4][4];

        preencherCrescente(t, 5);
        multiplicacao(t, 2);
        MostrarMatriz(t);
    }
    
}
