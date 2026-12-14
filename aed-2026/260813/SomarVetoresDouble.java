public class SomarVetoresDouble {

    public static void mostrarVetor(double[] v){
        int i;
        for(i=0; i < v.length; i++){
            System.out.print(v[i] + " ");
        }

        System.out.println();
    }

    public static double[] Vetor1(){
        double[] v = {1, 2, 3, 4, 5, 6, 7, 8.5, 9, 10};
        return v;
    }

    public static double[] Vetor2(){
        double[] v = {1, 2.3, 3, 4, 5, 6, 7, 8, 9, 10};
        return v;
    }

     public static double[] Vetor3(){
        double[] v = {1, 2, 3, 4, 5, 6.3, 7, 8, 9};
        return v;
    }

    public static double[] somar(double[] v, double[] z){
        int tamanho = 0;
        if(v.length > z.length){
            tamanho = v.length;
        }else{
            tamanho = z.length;
        }

        double[] soma;
        soma = new double[tamanho];

        for (int i = 0; i < soma.length; i++) {
            double valorV = 0;
            double valorZ = 0;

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
