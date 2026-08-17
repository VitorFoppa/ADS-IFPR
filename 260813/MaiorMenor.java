public class MaiorMenor {

        public static double[] Vetor1(){
        double[] v = {1, 2, 30.6, 4.3, 5, 6, -7.4, 8, 9, 10};
        return v;
    }

    public static double maior (double[] v){
        double menor = v[0];
        for (int i = 0; i < v.length; i++) {
            if(v[i] > menor){
                menor = v[i];
            }
        }
        return menor;
    }

    public static double menor (double[] v){
        double menor = v[0];
        for (int i = 0; i < v.length; i++) {
            if(v[i] < menor){
                menor = v[i];
            }
        }
        return menor;
    }

    public static void main(String[] args) {
        System.out.println(maior(Vetor1()));
        System.out.println(menor(Vetor1()));
    }
    
}
