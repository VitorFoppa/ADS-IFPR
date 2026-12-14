import java.io.IOException;
import java.util.Scanner;

public class Aula {

    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int valor;
        System.out.print(mensagem);
        valor = entrada.nextInt();
        return valor;
    }
    
    public static void main(String[] args) throws IOException{

        int senha = 0;
        
        do{
            
            senha = lerInteiro("Digite a Senha: ");
            if(senha != 2002){
                System.out.println("Senha invalida");
            }
        }while(senha != 2002);
        
        System.out.println("Acesso Permitido");
    }
}
