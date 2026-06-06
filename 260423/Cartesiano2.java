import java.util.Scanner;

public class Cartesiano2{
    
    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int valor;
        System.out.print(mensagem);
        valor = entrada.nextInt();
        return valor;
    }

    public static void main(String[] args) {
        int valor1, valor2;

        valor1 = lerInteiro("Digite o x: ");
        valor2 = lerInteiro("Digite o y: ");

        if(valor1 > 0 && valor2 > 0){
            System.out.println("1° quadrante");
        }else if(valor1 < 0 && valor2 > 0){
            System.out.println("2° quadrante");
        }else if(valor1 < 0 && valor2 < 0){
            System.out.println("3° quadrante");
        }else if(valor1 > 0 && valor2 < 0){
            System.out.println("4° quadrante");
        }else if(valor1 == 0 && valor2 == 0){
            System.out.println("Pertence a um eixo");
        }
    }
}