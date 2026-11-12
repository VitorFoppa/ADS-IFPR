public class Busca {

    public static int buscaSequencial(int[] conjunto_valores, int valor_procurado){
        int i;

        for(i=0;i<conjunto_valores.length; i++){
            if(conjunto_valores[i] == valor_procurado){
                //Retorna o índice em que o valor foi encontrado
                return i;
            }
        }

        //Retorna -1 caso o valor não tenha sido encontrado
        return -1;
    }

    public static int buscaBinaria(int[] vetor, int valor_buscar){

        int ini, fim, meio;

        ini = 0;
        fim = vetor.length;

        while(ini <= fim){
            meio = (int) (ini + fim) / 2;
            if( vetor[meio] == valor_buscar ){
                return meio;
            }else{
                if( valor_buscar < vetor[meio] ){
                    fim = meio -1;
                }else{
                    ini = meio +1;
                }
            }
        }

        return -1;
    }

    public static void main(String[] args){

        int[] vetorsequencial = {25, 12, 47, 8, 7, 50};
        System.out.println(buscaSequencial(vetorsequencial, 30));
        System.out.println(buscaSequencial(vetorsequencial, 7));

        System.out.println("====================================");

        int[] vetorbinario = {14, 27, 28, 32, 42, 48, 51};
        System.out.println(buscaBinaria(vetorbinario, 30));
        System.out.println(buscaBinaria(vetorbinario, 48));
        System.out.println(buscaBinaria(vetorbinario, 42));


    }
    
}
