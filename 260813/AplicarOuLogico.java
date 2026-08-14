public class AplicarOuLogico {

    public static void mostrarVetor(boolean[] v){
        int i;
        for(i=0; i < v.length; i++){
            System.out.print(v[i] + " ");
        }

        System.out.println();
    }

    public static boolean[] vetor(){
        boolean[] v = {false, false, false, false, false, false, true, false, false, true};
        return v;
    }
    
    public static boolean[] mascara(){
        boolean[] v = {true, false, true, false, true, false, false, false, false, true};
        return v;
    }

    public static boolean[] aplicarELogico (boolean[] v, boolean[] z){
        boolean[] vetor;
        vetor = new boolean[v.length];

        for(int i=0; i<v.length; i++){
            vetor[i] = v[i] || z[i];
        }

        return vetor;

    }

    public static void main(String[] args){
        mostrarVetor(aplicarELogico(vetor(), mascara()));
    }
    
}
