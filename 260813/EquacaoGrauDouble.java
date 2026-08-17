public class EquacaoGrauDouble {

    public static double[] Vetor(){
        double[] v = {1, 2.3, 3, 4, 5, 6, 7, 8, 9, 10};
        return v;
    }

    public static double somar(double[] v){
        double soma = 0;
        for (int i = 0; i < v.length; i++) {
            soma = soma + v[i];
        }
        return soma;
    }

    public static void main(String[] args) {
        System.out.println(somar(Vetor()));
    }
    
}
