import java.util.Scanner;

public class Desconto {
    
    public static Scanner entrada = new Scanner(System.in);

    public static double lerDouble(String mensagem){
        double valor;
        System.out.print(mensagem);
        valor = entrada.nextDouble();
        return valor;
    }

    public static void main(String[] args) {
        double salario, desconto;

        salario = lerDouble("Digite o salario: ");

        desconto = salario * 0.152;

        if(desconto < 1001){
            System.out.println(desconto);
        }else{
            System.out.println("1000");
        }
        entrada.close();
    }
}
