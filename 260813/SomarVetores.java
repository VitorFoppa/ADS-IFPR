public class SomarVetores {

    public static void mostrarVetor(int[] v){
        int i;
        for(i=0; i < v.length; i++){
            System.out.print(v[i] + " ");
        }

        System.out.println();
    }

    public static int[] Vetor1(){
        int[] v = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        return v;
    }

    public static int[] Vetor2(){
        int[] v = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        return v;
    }

     public static int[] Vetor3(){
        int[] v = {1, 2, 3, 4, 5, 6, 7, 8, 9};
        return v;
    }

    public static int[] somar(int[] v, int[] z){
        int tamanho = 0;
        if(v.length > z.length){
            tamanho = v.length;
        }else{
            tamanho = z.length;
        }

        int[] soma;
        soma = new int[tamanho];

        for (int i = 0; i < soma.length; i++) {
            int valorV = 0;
            int valorZ = 0;

            if(i < v.length){
                valorV = v[i];
            }else{
                valorV = 0;
            }

            if(i < z.length){
                valorZ = z[i];
            }else{
                valorZ = 0;
            }

            soma[i] = valorV + valorZ;

        }

        return soma;
    }

    public static void main(String[] args) {
        mostrarVetor(somar(Vetor1(), Vetor2()));
        mostrarVetor(somar(Vetor1(), Vetor3()));
    }
    
}
