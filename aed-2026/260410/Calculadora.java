import java.util.Scanner;

public class Calculadora {
    
    public static Scanner entrada = new Scanner(System.in);

    public static double lerInteiro(String mensagem){
        double valor;
        System.out.print(mensagem);
        valor = entrada.nextDouble();
        entrada.nextLine();
        return valor;
    }

    public static String lerString(String mensagem){
        String frase;
        System.out.print(mensagem);
        frase = entrada.nextLine();
        return frase;
    }

    public static void main(String[] args) {
        double n1, n2, total;
        String operador;

        total = 0;

        n1 = lerInteiro("Digite o 1 numero: ");
        operador = lerString("Digite o operador: ");
        n2 = lerInteiro("Digite o 2 numero: ");

        if(operador.equals("+")){
            total = n1 + n2;
        }
        if(operador.equals("-")){
            total = n1 - n2;
        };
        if(operador.equals("*")){
            total = n1 * n2;
        }
        if(operador.equals("/")){
            total = n1 / n2;
        }
        System.out.println(total);
    }
}
