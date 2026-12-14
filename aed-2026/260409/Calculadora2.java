import java.util.Scanner;

public class Calculadora2 {
    
    public static Scanner entrada = new Scanner(System.in);

    public static double lerDouble(String mensagem){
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

    @SuppressWarnings("ConvertToStringSwitch")
    public static void main(String[] args) {
        
        double n1;
        double n2;
        String operador;
        double total;

        n1 = lerDouble("Digite um valor: ");
        operador = lerString("Digite um operador: ");
        n2 = lerDouble("Digite outro valor: ");

        if(operador.equals("+")){
            total = n1+n2;
            System.out.print(total);
        }else if (operador.equals("-")){
            total = n1-n2;
            System.out.print(total);
        }else if (operador.equals("/")){
            total = n1/n2;
            System.out.print(total);
        }else if (operador.equals("*")){
            total = n1*n2;
            System.out.print(total);
        }

        entrada.close();
    }

}
