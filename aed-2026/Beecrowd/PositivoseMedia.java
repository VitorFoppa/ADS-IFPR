import java.util.Scanner;

public class PositivoseMedia {
    
    public static Scanner entrada = new Scanner(System.in);

    public static double lerInteiro(String mensagem){
        double valor;
        System.out.print(mensagem);
        valor = entrada.nextDouble();
        return valor;
    }

    public static void main(String[] args) {

        double x = 0;
        int i = 1;
        int contador = 0;
        double soma = 0;
        double media = 0;

        while(i <= 6){
            x = lerInteiro("");
            if(x > 0){
                contador++;
                soma = soma + x;
            }
            i++;
        }

        media = soma/contador;

        System.out.println(contador + " valores positivos");
        System.out.printf("%.1f", media);
        System.out.println();
    }
}
