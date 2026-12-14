public class IntersecaoCaractere {

    public static void mostrarVetor(char[] v){
        int i;
        for(i=0; i < v.length; i++){
            System.out.print(v[i] + " ");
        }

        System.out.println();
    }

    public static char[] Vetor1(){
        char[] v = {'a', 'b', 'c', 'd', 'e', 'f'};
        return v;
    }

    public static char[] Vetor2(){
        char[] v = {'b', 'z', 'c', 'x', 'y'};
        return v;
    }

    public static char[] conjunto(char[] v, char[] z){
        int contador = 0;

        for (int i = 0; i < v.length; i++) {
            for (int j = 0; j < z.length; j++) {
                if(v[i] == z[j]){
                    contador++;
                }
            }
        }

        char[] saida = new char[contador];
        int contador2 =0;

        for (int i = 0; i < v.length; i++) {
            for (int j = 0; j < z.length; j++) {
                if(v[i] == z[j]){
                    saida[contador2] = v[i];
                    contador2++;
                }
            }
        }

        return saida;
    }

    public static void main(String[] args) {
        mostrarVetor(conjunto(Vetor1(), Vetor2()));
    }
    
}
