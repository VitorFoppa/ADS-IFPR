public class VetorCaracteres {
    
    public static void mostrarVetor(char[] v){
    for(int i = 0; i < v.length; i++){
        if(v[i] == '\0'){
            System.out.print("'\\0' ");
        } else {
            System.out.print("'" + v[i] + "' ");
        }
    }
    System.out.println();
    }

    public static char[] alocarCaracteres (int v){
        char[] numeros = new char[v];
        for(int i=0; i < numeros.length; i++){
            numeros[i] = '\0';
        }
        return numeros;
    }

    public static void main(String[] args) {
        char[] vetor = alocarCaracteres(10);
        mostrarVetor(vetor);
    }
}
