import java.util.Scanner;

public class Maca {
    
    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int valor;
        System.out.print(mensagem);
        valor = entrada.nextInt();
        return valor;
    }

    public static void main(String[] args) {
        int valor;
        double preco;
        double total;

        valor = lerInteiro("Quantas maças voce comprou: ");

        if(valor < 12){
            preco = 0.30;
        }else{
            preco = 0.25;
        }

        total = valor*preco;

        System.out.println("R$ " + total);

        entrada.close();
    }
}
