import java.util.LinkedList;

public class InsercaoOrdenada {

    public static LinkedList<Integer> lista = new LinkedList<>();

    public static void adicionar(LinkedList<Integer> lista, int x){
        int i = 0;

        while (i < lista.size() && lista.get(i) < x) {
            i++;
        }

        lista.add(i, x);
    }

    public static void main(String[] args){
        adicionar(lista, 10);
        adicionar(lista, 5);
        adicionar(lista, 20);
        adicionar(lista, 8);
        adicionar(lista, 15);

        System.out.println("Inserções nessa ordem:");
        System.out.println(lista);
    }
    
}
