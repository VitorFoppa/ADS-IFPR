class No {
    No prox;
}

class Lista {
    No inicio;
    No fim;
    int tamanho;
}


public class Remover {

    private static No noNaPosicao(Lista l, int pos) {
        No atual = l.inicio;

        for (int i = 0; i < pos; i++) {
            atual = atual.prox;
        }

        return atual;
    }

    public static boolean remover(Lista l, int pos) {

        // Verifica se a posição é válida
        if (pos < 0 || pos >= l.tamanho) {
            return false;
        }

        No rem;

        // Remoção do primeiro elemento
        if (pos == 0) {

            rem = l.inicio;
            l.inicio = rem.prox;

            // Se era o único elemento da lista
            if (l.tamanho == 1) {
                l.fim = null;
            }

        } else {

            // Encontra o nó anterior ao que será removido
            No ant = noNaPosicao(l, pos - 1);

            rem = ant.prox;
            ant.prox = rem.prox;

            // Se removeu o último elemento,
            // o anterior passa a ser o fim
            if (pos == l.tamanho - 1) {
                l.fim = ant;
            }
        }

        l.tamanho--;

        return true;
    }

    public static void main(String[] args){
        
    }
}
