import java.util.Scanner;

public class NumerosDistintos{

    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int valor;
        System.out.print(mensagem);
        valor = entrada.nextInt();
        return valor;
    }

    public static void main(String args[]){

        int numero  =0;
        int i=0;
        int j;

        int[] valores;
        valores = new int[5];

        while(i <valores.length){
            boolean repetido = false;
            numero = lerInteiro("Digite um numero: ");

            for (j = 0; j < i; j++) {
                if (valores[j] == numero) {
                    repetido = true;
                    break;
                }
            }

            if (!repetido) {
                valores[i] = numero;
                i++;
            } else {
                System.out.println("Número repetido! Digite outro.");
            }
        }

        for(i = 0; i<valores.length; i++){
            System.out.println(valores[i]);
        }

    }
}