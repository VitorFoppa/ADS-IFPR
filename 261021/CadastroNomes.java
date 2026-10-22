import java.util.LinkedList;
import java.util.Scanner;

public class CadastroNomes {

    public static Scanner entrada = new Scanner(System.in);

    public static LinkedList<String> lista = new LinkedList<>();

    public static String lerString(String mensagem){
        String valor;
        System.out.print(mensagem);
        valor = entrada.next();
        return valor;
    }

    public static void adicionar(LinkedList<String> lista, String nome){
        lista.add(nome);
    }

    public static void main(String[] args){
        adicionar(lista, lerString("Digite um nome: "));
        adicionar(lista, lerString("Digite um nome: "));
        adicionar(lista, lerString("Digite um nome: "));

        System.out.println("Foram digitados " + lista.size() + " nomes.");
    }
    
}
