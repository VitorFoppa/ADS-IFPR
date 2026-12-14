import java.util.Scanner;

public class Comissao {
    
    public static Scanner entrada = new Scanner(System.in);

    public static double lerDouble(String mensagem){
        double numero;
        System.out.print(mensagem);
        numero = entrada.nextDouble();
        return numero;
    }

    public static void main(String[] args) {
        
        double valor, conta;

        valor = lerDouble("Digite o valor vendido: ");

        if(valor <= 1000){
            conta = valor*0.05;
            System.out.printf("R$ %.2f", conta);
        }else if(valor <= 5000){
            conta = valor*0.08;
            System.out.printf("R$ %.2f", conta);
        }else{
            conta = valor*0.12;
            System.out.printf("R$ %.2f", conta);
        }
        entrada.close();
    }
}