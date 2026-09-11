import java.io.IOException;
import java.io.FileWriter;
import java.util.Scanner;

public class Nome {
    public static Scanner entrada = new Scanner(System.in);

    public static String lerString(String mensagem){
        System.out.print(mensagem);
        return entrada.nextLine();
    }

    public static void arquivo(){
        FileWriter arq = null;
        try {
            arq = new FileWriter("aluno.txt");
            arq.write(lerString("Digite o seu nome: "));
            arq.close();
            
        } catch (IOException e) {
            System.err.println("Erro ao manipular o arquivo");
        }
    }

    public static void main(String[] args){
        arquivo();
    }
}
