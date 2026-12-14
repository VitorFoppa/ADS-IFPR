import java.util.Scanner;

public class ParesCincoNumeros {
    
    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int valor;
        System.out.print(mensagem);
        valor = entrada.nextInt();
        return valor;
    }

    public static void main(String[] args) {
        int x = 0;
        int acumulador = 0;

        for(int i=1; i<=5; i++){
            x = lerInteiro("");
            if(x%2 == 0){
                acumulador++;
            }
        }

        System.out.println(acumulador + " valores pares");
    }
}
