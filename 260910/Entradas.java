import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class Entradas {
        public static void lerArquivo(){
        try {
            FileReader arquivo = new FileReader("entradas.txt");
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

    public static void main(String[] args){
        lerArquivo();
    }
    
}
