public class AplicarMascara {

    public static void mostrarVetor(int[] v){
        int i;
        for(i=0; i < v.length; i++){
            System.out.print(v[i] + " ");
        }

        System.out.println();
    }

    public static int[] Vetor(){
        int[] v = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        return v;
    }
    
    public static boolean[] mascara(){
        boolean[] v = {true, false, true, false, true, false, false, false, false, true};
        return v;
    }

    public static int[] aplicarMascara(int[] v, boolean[] mascara){
        int acumulador = 0;
        int idx = 0;

        for(int i = 0; i<v.length; i++){
            if(mascara[i] == true){
                acumulador++;
            }
        }

        int[] novoVetor;
        novoVetor = new int[acumulador];

        for(int i = 0; i<v.length; i++){
            if(mascara[i] == true){
                novoVetor[idx] = v[i];
                idx++;
            }
        }

        return novoVetor;
    }

    public static void main(String[] args){

        mostrarVetor(aplicarMascara(Vetor(), mascara()));
    }
}
