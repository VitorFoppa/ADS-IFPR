import java.util.Scanner;

public class Bissexto {
    
    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int ano;
        System.out.print(mensagem);
        ano = entrada.nextInt();
        return ano;
    }

    public static void main(String[] args) {
        int ano;

        ano = lerInteiro("Digite o ano: ");

        if(ano % 400 == 0){
                System.out.println("Ano Bissexto");
        }else if(ano % 4 == 0){
            if(ano % 10 != 0){
                System.out.println("Ano Bissexto");
            }else{
                System.out.println("Não é Bissexto");
            }
        }else{
            System.out.println("Não é Bissexto");
        }
    }
}
