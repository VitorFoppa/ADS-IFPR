public class ContagemCondicional {

    public static int[][] preencherCrescente (int[][] matriz, int valor){
        int[][] novaMatriz = new int[matriz.length][matriz.length];
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                novaMatriz[i][j] = valor;
                valor++;
                
            }
            
        }
        return novaMatriz;
    }

    public static int contarMenor (int[][] matriz){
        int valor = 0;
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                if((matriz[i][j]) < 10){
                    System.out.println(matriz[i][j]);
                    valor++;
                }                
                
            }
            
        }
        return valor;
    }

    public static void main(String[] args) {
        int[][] t;
        t = new int[4][4];

        System.out.println(contarMenor(preencherCrescente(t, 5)));
    }
    
}
