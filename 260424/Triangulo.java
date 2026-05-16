import java.util.Scanner;

public class Triangulo{
    
    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int valor;
        System.out.print(mensagem);
        valor = entrada.nextInt();
        return valor;
    }

    public static void main(String[] args) {
        int valora, valorb, valorc;

        valora = lerInteiro("Digite o angulo a: ");
        valorb = lerInteiro("Digite o angulo b: ");
        valorc = lerInteiro("Digite o angulo c: ");

        if((valora + valorb + valorc) == 180){
            if(valora < 90 && valorb < 90 && valorc < 90){
                System.out.println("Acutângulo");
            }else if(valora == 90 || valorb == 90 || valorc == 90){
                System.out.println("Retângulo");
            }else if(valora > 90 || valorb > 90 || valorc > 90){
                System.out.println("Obtusângulo");
            }
        }else{
            System.out.println("Triangulo invalido.");
        }
    }
}