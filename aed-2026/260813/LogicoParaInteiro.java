public class LogicoParaInteiro {

    public static void mostrarVetor(int[] v){
        int i;
        for(i=0; i < v.length; i++){
            System.out.print(v[i] + " ");
        }

        System.out.println();
    }
    
    public static boolean[] mascara(){
        boolean[] v = {true, false, true, false, true, false, false, false, false, true};
        return v;
    }

    public static int[] logicoParaInteiro(boolean[] v){
        int[] novoVetor;
        novoVetor = new int[v.length];

        for(int i=0; i<v.length; i++){
            if(v[i] == true){
                novoVetor[i] = 1;
            }else{
                novoVetor[i] = 0;
            }
        }
        return novoVetor;
    }

    public static void main(String[] args){
        mostrarVetor(logicoParaInteiro(mascara()));
    }

    
}
