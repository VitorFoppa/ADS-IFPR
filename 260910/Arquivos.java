import java.io.FileWriter;


import java.io.IOException;
import java.io.FileReader;
import java.util.Scanner;

public class Arquivos {
    public static void ciclo(){
        FileWriter arq = null;

        try {
            arq = new FileWriter("dados.txt", true);   // 1. abertura
            for (int i = 0; i < 5; i++) {
            arq.write("Numero " + i +"\n");   // 2. manipulação
            }
            arq.close();                         // 3. fechamento
        } catch (IOException e) {
            System.err.println("Erro ao manipular o arquivo");
        }
    }

    public static void lerArquivo(){
        try {
            FileReader arquivo = new FileReader("dados.txt");
            Scanner entrada = new Scanner(arquivo);

            String linha;
            
            while(entrada.hasNext()){
                linha = entrada.nextLine();
                System.out.println(linha);
            }
            entrada.close();

        }catch (IOException e) {
            System.err.println("Erro ao manipular o arquivo");
        }
    }
    public static void main(String[] args) {
        //ciclo();
        lerArquivo();
    }
}