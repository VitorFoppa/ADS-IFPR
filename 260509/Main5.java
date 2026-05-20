import java.util.Scanner;

public class Main5 {

    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiroNaoNegativo(String mensagem){
        int valor_inteiro;
        do{
            System.out.print(mensagem);
            valor_inteiro = entrada.nextInt();
        }while(valor_inteiro < 0);

        return valor_inteiro;
    }

    public static int lerInteiroPositivo(String mensagem){
        int valor_inteiro;
        do{
            System.out.print(mensagem);
            valor_inteiro = entrada.nextInt();
        }while(valor_inteiro <= 0);

        return valor_inteiro;
    }


      public static void main(String[] args) {
   /*   int i;
        int valor_inteiro;

        valor_inteiro = lerInteiroNaoNegativo("Entre com um valor não negativo: ");

        System.out.println("Numero valido: " + valor_inteiro);
    } */

        int i;
        int n;

        n = lerInteiroPositivo("DIgite um valor: ");

        for(i=1; i<n; i++){
            if(n%i==0){
                System.out.println(i);
            }
        }
    }
}
