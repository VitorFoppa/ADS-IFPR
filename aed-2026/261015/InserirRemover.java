import java.util.LinkedList;
import java.util.Scanner;

public class InserirRemover {

    public static Scanner entrada = new Scanner(System.in);

    public static String lerString(String mensagem) {
        String valor_real;
        System.out.print(mensagem);
        valor_real = entrada.next();
        return valor_real;
    }

    public static int lerInteiro(String mensagem) {
        int valor_real;
        System.out.print(mensagem);
        valor_real = entrada.nextInt(); 
        return valor_real;
    }
    

    public static void main(String[] args){

        LinkedList<String> lista = new LinkedList<>();

        int verificar = 4;
        while(verificar != 0){
            verificar = lerInteiro("Digite 1 para adicionar um nome a lista. 2 para remover. 0 para encerrar: ");
        
            if(verificar == 1){
                lista.add(lerString("Digite um nome para inserir: "));
            }
            if(verificar == 2){
                lista.remove(lerString("Digite um nome para remover: "));
            }
        }
        System.out.println(lista);
    
}
    
}
