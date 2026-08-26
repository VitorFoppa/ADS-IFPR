public class Matrizes {

    public static void main(String[] args) {
        
        int[][] m;

        m = new int[2][2];

        m[0][0] = 10;
        m[0][1] = 11;
        m[1][0] = 20;
        m[1][1] = 21;

        for (int i = 0; i < m.length; i++) {
            System.out.print("[");
            for (int j = 0; j < m[i].length; j++) {
                if(j == (m[i].length)-1){
                    System.out.print(m[i][j] + "]");
                }else{
                    System.out.print(m[i][j] + " ");
                }
                
            }
            System.out.println();
            
        }

        System.out.println(m[1][1]);


        int[][] t;

        t = new int[8][5];

        int valor = 6;

        for (int i = 0; i < t.length; i++) {
            System.out.print("[");
            for (int j = 0; j < t[i].length; j++) {
                t[i][j] = valor;
                if(j == (t[i].length)-1){
                    System.out.print(t[i][j] + "]");
                }else{
                    System.out.print(t[i][j] + " ");
                }
                
            }
            System.out.println();
            
        }
        System.out.println();

        MostrarMatriz(t);
        System.out.println();
        alterarMatriz(t, 9);
        System.out.println();
        MostrarMatriz(t);
        System.out.println();
        preencherCrescente(t, 2);
        MostrarMatriz(t);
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
    
    public static void alterarMatriz (int[][] matriz, int valor){
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                matriz[i][j] = valor;
                
            }
            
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
    
}
