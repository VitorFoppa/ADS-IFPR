import java.util.Scanner;

public class IdentificandoErros {

    public static Scanner entrada = new Scanner(System.in);

    public static String lerInteiro(String mensagem){
        String valor;
        System.out.print(mensagem);
        valor = entrada.next();
        return valor;
    }

    public static void main(String[] args){
        String s = lerInteiro("Digite seu nome: ");

        if (s.equals("Admin")){
            System.out.println("Acesso permitido para " + s.toUpperCase());
        }else{
            System.out.println("Acesso negado para " + s);
        }
    }
    
}
