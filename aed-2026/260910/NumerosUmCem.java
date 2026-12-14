import java.io.FileWriter;
import java.io.IOException;

public class NumerosUmCem {
    public static void arquivo(){
        FileWriter arq = null;
        
        try{
            arq = new FileWriter("numeros_1_a_100.txt");
            for(int i = 1; i<=100; i++){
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
