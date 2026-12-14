public class AplicarMascaraValores {

    public static boolean[] mascara(){
        boolean[] v = {true, false, true, false, true, false, false, false, false, true};
        return v;
    }

    //real

    public static void mostrarVetorReal(double[] v){
        int i;
        for(i=0; i < v.length; i++){
            System.out.print(v[i] + " ");
        }

        System.out.println();
    }

    public static double[] VetorReal(){
        double[] v = {1.2, 2.3, 3.5, 4.7, 5.6, 6.43, 7.7, 8.2, 9.4, 10.8};
        return v;
    }

    public static double[] aplicarMascaraReal(double[] v, boolean[] mascara){
        int acumulador = 0;
        int idx = 0;

        for(int i = 0; i<v.length; i++){
            if(mascara[i] == true){
                acumulador++;
            }
        }

        double[] novoVetor;
        novoVetor = new double[acumulador];

        for(int i = 0; i<v.length; i++){
            if(mascara[i] == true){
                novoVetor[idx] = v[i];
                idx++;
            }
        }

        return novoVetor;
    }

    //caractere

    public static void mostrarVetorCaractere(char[] v){
        int i;
        for(i=0; i < v.length; i++){
            System.out.print(v[i] + " ");
        }

        System.out.println();
    }

    public static char[] VetorCaractere(){
        char[] v = {'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j'};
        return v;
    }

    public static char[] aplicarMascaraCaractere(char[] v, boolean[] mascara){
        int acumulador = 0;
        int idx = 0;

        for(int i = 0; i<v.length; i++){
            if(mascara[i] == true){
                acumulador++;
            }
        }

        char[] novoVetor;
        novoVetor = new char[acumulador];

        for(int i = 0; i<v.length; i++){
            if(mascara[i] == true){
                novoVetor[idx] = v[i];
                idx++;
            }
        }

        return novoVetor;
    }

    //logico

    public static void mostrarVetorLogico(boolean[] v){
        int i;
        for(i=0; i < v.length; i++){
            System.out.print(v[i] + " ");
        }

        System.out.println();
    }

    public static boolean[] VetorLogico(){
        boolean[] v = {true, false, true, false, true, false, true, false, true, false};
        return v;
    }

    public static boolean[] aplicarMascaraLogico(boolean[] v, boolean[] mascara){
        int acumulador = 0;
        int idx = 0;

        for(int i = 0; i<v.length; i++){
            if(mascara[i] == true){
                acumulador++;
            }
        }

        boolean[] novoVetor;
        novoVetor = new boolean[acumulador];

        for(int i = 0; i<v.length; i++){
            if(mascara[i] == true){
                novoVetor[idx] = v[i];
                idx++;
            }
        }

        return novoVetor;
    }

    //String

    public static void mostrarVetorString(String[] v){
        int i;
        for(i=0; i < v.length; i++){
            System.out.print(v[i] + " ");
        }

        System.out.println();
    }

    public static String[] VetorString(){
        String[] v = {"banana", "uva", "maca", "pera", "abacate", "abacaxi", "morango", "goiaba", "manga", "tomate"};
        return v;
    }

    public static String[] aplicarMascaraString(String[] v, boolean[] mascara){
        int acumulador = 0;
        int idx = 0;

        for(int i = 0; i<v.length; i++){
            if(mascara[i] == true){
                acumulador++;
            }
        }

        String[] novoVetor;
        novoVetor = new String[acumulador];

        for(int i = 0; i<v.length; i++){
            if(mascara[i] == true){
                novoVetor[idx] = v[i];
                idx++;
            }
        }

        return novoVetor;
    }

    public static void main(String[] args){

        mostrarVetorReal(aplicarMascaraReal(VetorReal(), mascara()));
        mostrarVetorCaractere(aplicarMascaraCaractere(VetorCaractere(), mascara()));
        mostrarVetorLogico(aplicarMascaraLogico(VetorLogico(), mascara()));
        mostrarVetorString(aplicarMascaraString(VetorString(), mascara()));
    }
    
}
