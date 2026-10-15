import java.util.LinkedList;

public class Listas2{

    public static void main(String[] args) {

    LinkedList<String> lista = new LinkedList<>();

    lista.add("A");
    System.out.println(lista);
    System.out.println("================");
    lista.add("B");
    System.out.println(lista);
    System.out.println("================");
    lista.add("C");
    System.out.println(lista);
    System.out.println("================");
    lista.add(1, "X");    
    System.out.println(lista);
    System.out.println("================");
    lista.remove(2);
    System.out.println(lista);
    System.out.println("================");
    lista.indexOf("x");
    System.out.println(lista);
    System.out.println("================");
    lista.get(1);
    System.out.println(lista);
    System.out.println("================");
    lista.set(1, "Z");
    System.out.println(lista);
    System.out.println("================");
    lista.addFirst("I");
    System.out.println(lista);
    System.out.println("================");
    lista.removeLast();
    System.out.println(lista);
    System.out.println("================");
    }

}