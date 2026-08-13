public class RemoverRepetidos {

    public static void mostrarVetor(int[] v){
        for (int i = 0; i < v.length; i++){
            System.out.print(v[i] + " ");
        }
        System.out.println();
    }

    public static int[] removerRepetidos(int[] v){
        int[] temp = new int[v.length];
        int count = 0;

        for (int i = 0; i < v.length; i++){
            boolean jaExiste = false;

            for (int z = 0; z < count; z++){
                if (temp[z] == v[i]){
                    jaExiste = true;
                    break;
                }
            }

            if (!jaExiste){
                temp[count] = v[i];
                count++;
            }
        }

        int[] saida = new int[count];
        for (int i = 0; i < count; i++){
            saida[i] = temp[i];
        }

        return saida;
    }

    public static void main(String[] args){
        int[] numeros = {5, 8, 4, 3, 2, 8, 2, 9, 3, 4, 9, 0};
        mostrarVetor(removerRepetidos(numeros));
    }
}