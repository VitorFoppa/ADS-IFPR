import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class IntervaloFlexivel {
    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int numero;
        System.out.print(mensagem);
        numero = entrada.nextInt();
        return numero;
    }

    public static void arquivo(){
        FileWriter arq = null;
        try{
            arq = new FileWriter("numeros_intervalo_b_a.txt");
            int a = lerInteiro("Digite o valor inicial: ");
            int b = lerInteiro("Digite o valor final: ");

            for(int i = a; i >= b; i--){
                arq.write("" + i + "\n");
            }

            arq.close();

        } catch (IOException e){
            System.err.println("Erro ao manipular o arquivo");
        }
    }

    public static void main(String[] args){
        arquivo();
    }
    
}

