import java.util.Scanner;

public class IntervaloValores {

    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int valor;
        System.out.print(mensagem);
        valor = entrada.nextInt();
        return valor;
    }

    public static void main(String[] args) {
        int x, z;

        x = 0;
        z = 0;

        x = lerInteiro("Digite o valor inicial: ");
        z = lerInteiro("Digite o valor final: ");
        
        if(x < z){
            while(x <= z){
                System.out.println(x);
                x = x + 1;
            }
        }else{
            while(x >= z){
                System.out.println(x);
                x = x - 1;
            }
        }
    }
}