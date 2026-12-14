public class SomaRegiao {

    public static int[][] matriz(){
        int[][] X = {   {16, 17, 18, 19, 20},
                        {1, 2, 3, 4, 5}, 
                        {6, 7, 8, 9, 10}, 
                        {11, 12, 13, 14, 15}, 
                        {16, 15, 18, 19, 20} };

        return X;
    }
    
    public static int somaDiagona(int[][] novaMatriz){
        int valor = 0;

        for (int i = 0; i < novaMatriz.length; i++) {
            for (int j = 0; j < novaMatriz[i].length; j++) {
                if(i == j){
                    valor = valor + novaMatriz[i][j];
                }   
            }
        }

        return valor;
    }

    public static int somaAcima(int[][] novaMatriz){
        int valor = 0;

        for (int i = 0; i < novaMatriz.length; i++) {
            for (int j = 0; j < novaMatriz[i].length; j++) {
                if(i < j){
                    valor = valor + novaMatriz[i][j];
                }   
            }
        }

        return valor;
    }

    public static int somaAbaixo(int[][] novaMatriz){
        int valor = 0;

        for (int i = 0; i < novaMatriz.length; i++) {
            for (int j = 0; j < novaMatriz[i].length; j++) {
                if(i > j){
                    valor = valor + novaMatriz[i][j];
                }   
            }
        }

        return valor;
    }

    public static void main(String[] args){
        System.out.println(somaDiagona(matriz()));
        System.out.println(somaAcima(matriz()));
        System.out.println(somaAbaixo(matriz()));
    }
}
