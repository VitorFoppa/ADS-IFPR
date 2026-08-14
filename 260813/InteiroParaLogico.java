public class InteiroParaLogico {

    public static void mostrarVetor(boolean[] v){
        int i;
        for(i=0; i < v.length; i++){
            System.out.print(v[i] + " ");
        }

        System.out.println();
    }
    
    public static int[] mascara(){
        int[] v = {1, 0, 1, 0, 1, 0, 0, 0, 0, 10};
        return v;
    }

    public static boolean[] logicoParaInteiro(int[] v){
        boolean[] novoVetor;
        novoVetor = new boolean[v.length];

        for(int i=0; i<v.length; i++){
            if(v[i] == 0){
                novoVetor[i] = false;
            }else{
                novoVetor[i] = true;
            }
        }
        return novoVetor;
    }

    public static void main(String[] args){
        mostrarVetor(logicoParaInteiro(mascara()));
    }
    
}
