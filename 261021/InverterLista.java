
class No {
    int valor;
    No prox;
}

class Lista {
    No inicio;
    No fim;
    int tamanho;
}

public class InverterLista {

    // Adiciona um elemento no final da lista
    public static void adicionarLista(Lista l, int x) {
        No novo = new No();
        novo.valor = x;
        novo.prox = null;

        if (l.inicio == null) {
            // Lista vazia: o novo nó é o início e o fim
            l.inicio = novo;
            l.fim = novo;
        } else {
            // Adiciona depois do último nó
            l.fim.prox = novo;
            l.fim = novo;
        }

        l.tamanho++;
    }

    // Inverte a lista sem criar novos nós
    public static void inverter(Lista l) {
        No anterior = null;
        No atual = l.inicio;
        No proximo;

        while (atual != null) {
            proximo = atual.prox;
            atual.prox = anterior;

            anterior = atual;
            atual = proximo;
        }

        // O início antigo passa a ser o fim
        l.fim = l.inicio;

        // O último nó percorrido passa a ser o início
        l.inicio = anterior;
    }

    // Imprime os elementos da lista
    public static void imprimirLista(Lista l) {
        No atual = l.inicio;

        while (atual != null) {
            System.out.print(atual.valor + " -> ");
            atual = atual.prox;
        }

        System.out.println("null");
    }

    public static void main(String[] args) {
        Lista lista = new Lista();

        adicionarLista(lista, 28);
        adicionarLista(lista, 24);
        adicionarLista(lista, 23);
        adicionarLista(lista, 26);

        System.out.println("Lista original:");
        imprimirLista(lista);

        inverter(lista);

        System.out.println("Lista invertida:");
        imprimirLista(lista);

        System.out.println("Tamanho: " + lista.tamanho);
    }
}
