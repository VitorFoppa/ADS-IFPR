import java.util.Scanner;

public class SenhaFixa{

    public static Scanner entrada = new Scanner(System.in);
 
    public static int LerInteiro(String mensagem){
        System.out.print(mensagem);
        return entrada.nextInt();
    }

    public static void main(String[] args){
        int senha, senha_correta;

        senha_correta = 2002;

        do { 
            senha = LerInteiro("Digite a senha: ");
            if(senha != senha_correta){
                System.out.println("Senha invalida. Tente novamente");
            }
        } while (senha != senha_correta);
        System.out.println("Acesso permitido");
    }
}