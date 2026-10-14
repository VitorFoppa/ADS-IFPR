class No {
    int valor;
    No prox;
}

class Lista {
    No inicio;
}

public class Listas{

    public static void mostrarLista(Lista l){
        No atual;

        atual = l.inicio;

        while(atual != null){
            System.out.println(atual.valor);
            atual = atual.prox;
        }
    }

    public static void adicionarLista(Lista l, int x){
        No atual;
        atual = l.inicio;

        if(atual == null){
            No novo = new No();
            novo.valor = x;
        }else{        
            while(atual.prox != null){
                atual = atual.prox;
            }

            No novo = new No();
            novo.valor = x;

            atual.prox = novo;
        }
    }

    public static void removerLista(Lista l, int pos){
        int pos_count = 1;
        No atual;

        atual = l.inicio;

        while(pos_count < pos){
            atual = atual.prox;
            pos_count++;
        }

        atual.prox = atual.prox.prox;
    }

    public static void main(String[] args){
        No novo;
        Lista lista;
        No atual;

        lista = new Lista();
        novo = new No();

        novo.valor = 15;

        lista.inicio = novo;

        atual = novo;
        novo = new No();
        novo.valor = 18;
        atual.prox = novo;

        atual = novo;
        novo = new No();
        novo.valor = 97;
        atual.prox = novo;

        atual = novo;
        novo = new No();
        novo.valor = 34;
        atual.prox = novo;

        atual = novo;
        novo = new No();
        novo.valor = 6;
        atual.prox = novo;

        System.out.println(novo.valor);
        System.out.println(lista.inicio.valor);
        System.out.println(lista.inicio.prox.valor);
        System.out.println(lista.inicio.prox.prox.valor);
        System.out.println(lista.inicio.prox.prox.prox.valor);
        System.out.println(lista.inicio.prox.prox.prox.prox.valor);

        mostrarLista(lista);
        adicionarLista(lista, 28);
        mostrarLista(lista);
        removerLista(lista, 2);
        mostrarLista(lista);

        
    }
}