public class CadeiaCaracteres {
    public static void mostrarVetor(String[] v){
    for(int i = 0; i < v.length; i++){
        System.out.print("\"" + v[i] + "\" ");
    }
    System.out.println();
    }

    public static String[] alocarCadeiasDeCaracteres (int v){
        String[] numeros = new String[v];
        for(int i=0; i < numeros.length; i++){
            numeros[i] = "";
        }
        return numeros;
    }

    public static void main(String[] args) {
        String[] vetor = alocarCadeiasDeCaracteres(10);
        mostrarVetor(vetor);
    }
}
