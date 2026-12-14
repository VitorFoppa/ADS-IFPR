public class Merge {

    public static void mostrarVetor(int[] v){
        int i;
        for(i=0; i < v.length; i++){
            System.out.print(v[i] + " ");
        }

        System.out.println();
    }

    public static void mergeSort_intercalar_aux(int[] v, int ini, int meio, int fim, int[] aux){
    int i=ini, j=meio, k=ini;

    while( i < meio && j < fim ){
        if( v[i] <= v[j] ){
            aux[k] = v[i];
            i++;
        }else{
            aux[k] = v[j];
            j++;
        }
        k++;
    }

    while( i < meio ){
        aux[k] = v[i];
        i++;
        k++;
    }

    while( j < fim ){
        aux[k] = v[j];
        j++;
        k++;
    }

    //os dados ordenados foram salvos no vetor aux. 
    // é necessário copiá-los de volta ao vetor v
    for(k=ini; k<fim; k++){
        v[k] = aux[k];
    }
}

    public static void troca(int[] v, int i, int j){
        int tmp = v[i];
        v[i] = v[j];
        v[j] = tmp;
    }

public static int[] vetorSubVetor_copia(int []v, int ini, int fim){
    int i, k=0;
    int[] sub_vetor = new int[fim - ini];
    
    for(i=ini; i<fim; i++){ //<- o valor na posição fim não é copiado
        sub_vetor[k] = v[i];
        k++;
    }
    return sub_vetor;
}

public static void divisao(int[] v){
    int[] ve, vd;
    int meio;

    meio = v.length/2; //obtém apenas a divisão inteira
    ve = vetorSubVetor_copia(v, 0, meio); //do início até a posição meio-1
    vd = vetorSubVetor_copia(v, meio, v.length); //de meio até tamanho-1
}

public static int[] mergeSort_intercalar(int[] va, int[] vb){
    int i=0, j=0, k=0;
    int[] vr = new int[va.length + vb.length];

    //enquanto ambos i e j ainda apontem dentro dos vetores
    while( i < va.length && j < vb.length){
        if(va[i]<=vb[j]){ //o menor dos valores apontados por i e j deve ser incluído em vr
            vr[k] = va[i];
            i++;
        }else{
            vr[k] = vb[j];
            j++;
        }
        k++;
    }
    //caso j já esteja fora de vb, basta incluir os valores de va.
    while(i<va.length){
        vr[k] = va[i]; 
        i++;
        k++;
    }

    //caso i já esteja fora de va, basta incluir os valores de vb.
    while(j<vb.length){
        vr[k] = vb[j];
        j++;
        k++;
    }

    return vr;
}

public static int[] mergeSort_rec(int[] v){
    int[] vr, ve_ordenado, vd_ordenado;
    if(v.length <=1){  // <- fim da recursão
        return v;
    }

    //Fase da divisão
    int[] ve, vd;
    int meio;

    meio = v.length/2; //divisão inteira
    ve = vetorSubVetor_copia(v, 0, meio); //do início até a posição meio-1
    vd = vetorSubVetor_copia(v, meio, v.length); //de meio até tamanho-1

    //Recursivamente, ordena os vetores da esquerda e da direita
    ve_ordenado = mergeSort_rec(ve);
    vd_ordenado = mergeSort_rec(vd);

    //Fase da intercalação
    vr = mergeSort_intercalar(ve_ordenado, vd_ordenado);

    return vr;
}

    public static void main(String[] args){
        int[] vetor = {4, 1, 7, 0, 8, 5, 2, 9, 6, 3};
        mostrarVetor(vetor);
        vetor = mergeSort_rec(vetor);   // <- guarda o retorno
        mostrarVetor(vetor);
    }
}
