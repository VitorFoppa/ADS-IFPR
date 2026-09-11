import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class QuantidadeValores {
        public static void lerArquivo(){
        try {
            FileReader arquivo = new FileReader("valores.txt");
            Scanner entrada = new Scanner(arquivo);

            int quantidade = entrada.nextInt();

            int[] vetor = new int[quantidade];
            
            for(int i = 0; i<quantidade; i++){
                vetor[i] = entrada.nextInt();
            }

            for(int j = 0; j<vetor.length; j++){
                System.out.println(vetor[j]);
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
