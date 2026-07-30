import java.util.Scanner;

public class NegativosZero {

    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int valor;
        System.out.print(mensagem);
        valor = entrada.nextInt();
        return valor;
    }

    public static void main(String args[]){
        int[] valores;
        valores = new int[10];
        int i;

        for(i = 0; i<valores.length; i++){
            valores[i] = lerInteiro("Digite o valor: ");
        }

        for(i = 0; i<valores.length; i++){
            System.out.print(valores[i] + " ");
        }

        for(i = 0; i<valores.length; i++){
            if(valores[i] < 0){
                valores[i] = 0;
            }
        }

        System.out.println();

        for(i = 0; i<valores.length; i++){
            System.out.print(valores[i] + " ");
        }


    }
}