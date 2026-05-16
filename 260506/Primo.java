import java.util.Scanner;

public class Primo {

    public static Scanner entrada = new Scanner(System.in);

    public static double lerInteiro(String mensagem){
        double valor;
        System.out.print(mensagem);
        valor = entrada.nextDouble();
        return valor;
    }

    public static void main(String[] args) {
        double x;
        double i;       
        double z;

        z = 0;        
        x = lerInteiro("Digite um valor: ");

        for(i=1; i<=x; i=i+1){
            if(x%i ==0){
                z++;
            }
        }

        if(z == 2){
            System.out.println("É primo");
        }else{
            System.out.println("Não é primo");
        }
    }
}
