import java.util.Scanner;

public class cabecalho {

    public static Scanner entrada = new Scanner(System.in);

    public static String lerString(String mensagem){
        String frase;

        System.out.print(mensagem);

        frase = entrada.nextLine();

        return frase;
    }

    public static int lerInteiro(String mensagem){
        int inteiro;

        System.out.print(mensagem);

        inteiro = entrada.nextInt();

        return inteiro;
    }
    
    public static void main(String[] args){

        //variaveis
        String comercio;
        String responsavel;
        int mes;

        //entradas
        comercio = lerString("Digite o nome do estabeleciimento: ");

        responsavel = lerString("Digite o nome do responsavel: ");

        mes = lerInteiro("Digite o mes: ");

        //saidas
        System.out.println("=======================================");
        System.out.println("Empresa: " + comercio);
        System.out.println("Responsavel: " + responsavel);
        if(mes >= 1 && mes <= 12){
            System.out.println("Referencia: Mes " + mes);
        }else{
            System.out.println("Mes invalido!");
        }
        System.out.println("========================================");

        entrada.close();
    }
}
