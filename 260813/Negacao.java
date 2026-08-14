public class Negacao {

    public static void mostrarVetor(boolean[] v){
        int i;
        for(i=0; i < v.length; i++){
            System.out.print(v[i] + " ");
        }

        System.out.println();
    }

    public static boolean[] Vetor (){
        boolean[] v = {true, true, false, false, true, false};
        return v;
    }

    public static boolean[] nao (boolean[] v){
        for(int i=0; i<v.length; i++){
            if(v[i]==true){
                v[i]=false;
            }
            else {
                v[i]=true;
            }
        }
        return v;
    }

    public static void main(String[] args) {

        mostrarVetor(Vetor());
        mostrarVetor(nao(Vetor()));
        
    }
    
}
