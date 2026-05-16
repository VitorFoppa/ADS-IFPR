import java.util.Scanner;

public class Ex03 {
    
    public static Scanner entrada = new Scanner(System.in);

    public static double lerDouble(String mensagem){
        double valor;
        System.out.print(mensagem);
        valor = entrada.nextDouble();
        return valor;
    }
    public static void main(String[] args) {
        double D, C, M;

        D = lerDouble("Digite a distancia percorida: ");
        C = lerDouble("Digite o combustivel gasto: ");

        M = D / C;

        System.out.println("O consumo foi de " + M + " Km/L");
        entrada.close();
    }
}
