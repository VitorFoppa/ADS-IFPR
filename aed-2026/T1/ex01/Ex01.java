import java.util.Scanner;

public class Ex01 {
    
    public static Scanner entrada = new Scanner(System.in);

    public static double lerDouble(String mensagem){
        double valor;
        System.out.print(mensagem);
        valor = entrada.nextDouble();
        return valor;
    }
    public static void main(String[] args) {
        double a, b, c, d, x1, x2, y1, y2;

        a = lerDouble("Digite o valor de a: ");
        b = lerDouble("Digite o valor de b: ");
        c = lerDouble("Digite o valor de c: ");
        d = lerDouble("Digite o valor de d: ");
        x1 = lerDouble("Digite o valor de x1: ");
        x2 = lerDouble("Digite o valor de x2: ");

        y1 = a*x1+b*x2;
        y2 = c*x1+d*x2;

        System.out.println(y1);
        System.out.println(y2);
        
        entrada.close();
    }
}
