import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class LinhasPalavras {
    public static void lerArquivo(){
        try{
            FileReader arquivo = new FileReader("LinhasPalavras.txt");
            Scanner entrada = new Scanner(arquivo);

            int palavras = 0;
            int linhas = 0;

            while(entrada.hasNextLine()){
                String linha = entrada.nextLine();
                linhas++;

                Scanner palavrasLinha = new Scanner(linha);

                while (palavrasLinha.hasNext()) {
                    palavras++;
                    palavrasLinha.next();
                }

                palavrasLinha.close();
            }

            arquivo.close();

            System.out.println("Palavras: " + palavras);
            System.out.println("Linhas: " + linhas);

        } catch (IOException e){
            System.err.println("Erro ao ler o arquivo");
        }
    }
    public static void main(String[] args){
        lerArquivo();
    }
    
}
