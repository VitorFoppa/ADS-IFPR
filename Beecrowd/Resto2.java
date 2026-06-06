import java.util.Scanner;

public class Resto2 {
    
    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int valor;
        System.out.print(mensagem);
        valor = entrada.nextInt();
        return valor;
    }

    public static void main(String[] args) {

        int x = lerInteiro("");
        int i = 1;

        if(x < 10000){
            while(i <= 10000){
                if(i%x == 2){
                    System.out.println(i);
                }
                i++;

            }
        }
    }
}
