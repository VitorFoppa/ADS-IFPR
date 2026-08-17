public class UniaoCaractere {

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

    public static char[] uniao(char[] v, char[] z) {
        char[] aux = new char[v.length + z.length];
        int contador = 0;


        for (int i = 0; i < v.length; i++) {
            boolean existe = false;

            for (int j = 0; j < contador; j++) {
                if (aux[j] == v[i]) {
                    existe = true;
                    break;
                }
            }

            if (!existe) {
                aux[contador] = v[i];
                contador++;
            }
        }

        for (int i = 0; i < z.length; i++) {
            boolean existe = false;

            for (int j = 0; j < contador; j++) {
                if (aux[j] == z[i]) {
                    existe = true;
                    break;
                }
            }

            if (!existe) {
                aux[contador] = z[i];
                contador++;
            }
        }

        char[] fim = new char[contador];
        for (int i = 0; i < contador; i++) {
            fim[i] = aux[i];
        }

        return fim;
    }

    public static void main(String[] args) {
        mostrarVetor(uniao(Vetor1(), Vetor2()));
    }
    
}
