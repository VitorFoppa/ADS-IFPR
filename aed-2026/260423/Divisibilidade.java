import java.util.Scanner;

public class Divisibilidade{
    
    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int valor;
        System.out.print(mensagem);
        valor = entrada.nextInt();
        return valor;
    }

    public static void main(String[] args) {
        int valor;

        valor = lerInteiro("Digite o valor: ");

        if(valor % 6 == 0){
            System.out.println("Divisível por 6");
        }else if(valor % 3 == 0){
            System.out.println("Múltiplo de 3");
        }else if(valor % 2 == 0){
            System.out.println("Par");
        }else{
            System.out.println("Nenhum");
        }
        entrada.close();
    }
}