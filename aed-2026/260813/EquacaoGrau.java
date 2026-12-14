public class EquacaoGrau {

    public static int[] Vetor(){
        int[] v = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        return v;
    }

    public static int somar(int[] v){
        int soma = 0;
        for (int i = 0; i < v.length; i++) {
            soma = soma + v[i];
        }
        return soma;
    }

    public static void main(String[] args) {
        System.out.println(somar(Vetor()));
    }
    
}
