public class MaiorValor {

    public static int[] Vetor1(){
        int[] v = {1, 2, 30, 4, 5, 6, -7, 8, 9, 10};
        return v;
    }

    public static int menor (int[] v){
        int menor = v[0];
        for (int i = 0; i < v.length; i++) {
            if(v[i] > menor){
                menor = v[i];
            }
        }
        return menor;
    }

    public static void main(String[] args) {
        System.out.println(menor(Vetor1()));
    }
    
}
