import java.util.Scanner;

public class Equacao {

    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int valor;
        System.out.print(mensagem);
        valor = entrada.nextInt();
        return valor;
    }

    public static double[] Vetor1(){
        double[] v = {13, 24, 33, 4, 5, 6, 7, 8, 92, 10};
        return v;
    }

    public static double calcularEquacao(double[] coeficientes, double x) {
        double resultado = 0;
        double potencia = 1;

        for (int i = 0; i < coeficientes.length; i++) {
            resultado = resultado + (coeficientes[i] * potencia);
            potencia = potencia * x;
        }

        return resultado;
    }

    public static void main(String[] args) {
        System.out.println(calcularEquacao(Vetor1(), lerInteiro("Digite um numero: ")));
    }
    
}
