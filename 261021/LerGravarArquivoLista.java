import java.util.LinkedList;
import java.util.Scanner;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class LerGravarArquivoLista {
    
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

    public static void gravarNomesEmArquivo(){
        FileWriter arq = null;

        try {
            arq = new FileWriter("dados.txt");   // 1. abertura
            for (String nome : lista) {
                arq.write(nome + "\n");
            }
            arq.close();                         // 3. fechamento
        } catch (IOException e) {
            System.err.println("Erro ao manipular o arquivo");
        }
    }

public static void lerNomesDeArquivo() {
    try {
        BufferedReader arq = new BufferedReader(
            new FileReader("dados.txt")
        );

        String nome;

        while ((nome = arq.readLine()) != null) {
            System.out.println(nome);
        }

        arq.close();

    } catch (IOException e) {
        System.err.println("Erro ao ler o arquivo: " + e.getMessage());
    }
}

    public static void main(String[] args){
        adicionar(lista, lerString("Digite um nome: "));
        adicionar(lista, lerString("Digite um nome: "));
        adicionar(lista, lerString("Digite um nome: "));
        gravarNomesEmArquivo();
        lerNomesDeArquivo();

    }
    
}

