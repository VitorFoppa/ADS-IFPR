import java.util.Scanner;

public class Ex07{

    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int valor;
        System.out.print(mensagem);
        valor = entrada.nextInt();
        return valor;
    }

    public static void main(String[] args) {
        int a = 0;
        int b = 0;
        boolean primo;

        a = lerInteiro("Digite um numero: ");
        b = lerInteiro("Digite um numero: ");

        //numero 1 escapa da logica, primeiro primo é 2 então corrijo o numero
        if(a == 1){
            a = 2;
        }

        //laço do numero a ser testado
        for (int i = a; i <= b; i++) {

            primo = true;

            //laço e tste do numero primo
            for (int j = 2; j < i; j++) {

                //se for divisivel para e parte para o proximo numero
                if (i % j == 0) {
                    primo = false;
                    break;
                }

            }

            if (primo) {
                System.out.println(i);
            }
        }
    }
}