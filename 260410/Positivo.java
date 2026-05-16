import java.util.Scanner;

public class Positivo {
    
    public static Scanner entrada = new Scanner(System.in);

    public static double lerDouble(String mensagem){
        double valor;
        System.out.print(mensagem);
        valor = entrada.nextDouble();
        return valor;
    }

    public static void main(String[] args) {
        double valor;

        valor = lerDouble("Digite o seu valor: ");

        if(valor > 0){
            if(valor % 2 == 0){
                System.out.println(valor + " é par e positivo.");
            }else{
                System.out.println(valor + " é impar e positivo.");
            }
        }else{
            if(valor % 2 == 0){
                System.out.println(valor + " é par e negativo.");
            }else{
                System.out.println(valor + " é impar e negativo.");
            }
        }
    }
}
