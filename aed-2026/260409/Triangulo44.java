import java.util.Scanner;

public class Triangulo44 {
    
    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int valor;
        System.out.print(mensagem);
        valor = entrada.nextInt();
        return valor;
    }

    public static void main(String[] args) {
        int valor1;
        int valor2;
        int valor3;

        valor1 = lerInteiro("Digite o 1 angulo: ");
        valor2 = lerInteiro("Digite o 2 angulo: ");
        valor3 = lerInteiro("Digite o 3 angulo: ");

        if(valor1 < valor2+valor3 && valor2 < valor1+valor3 && valor3 < valor1+valor2) {
            System.out.print("triangulo possivel");
        }else{
            System.out.print("Trigangulo impossivel");
        }
    }
}
