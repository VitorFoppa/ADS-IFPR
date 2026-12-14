import java.util.Scanner;

public class Divisao {
    
    public static Scanner entrada = new Scanner(System.in);

    public static double lerDouble(String mensagem){
        double valor;
        System.out.print(mensagem);
        valor = entrada.nextDouble();
        return valor;
    }

    public static void main(String[] args) {
        double valor;

        valor = lerDouble("Dite seu valor: ");

        if(valor % 2 == 0){
            System.out.println(valor + " é par.");
        }else{
            System.out.println(valor + " é impar.");
        }
    }
}
