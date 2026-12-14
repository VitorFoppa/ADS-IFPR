import java.util.Scanner;

public class Positivos {

    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int valor;
        System.out.print(mensagem);
        valor = entrada.nextInt();
        return valor;
    }

    public static void main(String[] args) {
        int numeros, i, x, pares, impares;

        numeros = 0;
        numeros = lerInteiro("Digite quantos numeros quer: ");

        i = 1;
        x = 0;
        pares = 0;
        impares = 0;

        while(i <= numeros){
            x = lerInteiro("Digite um valor: ");
            if(x < 0){
                pares = pares + 1;
            }else{
                impares = impares + 1;
            }
            i = i + 1;
        }
        System.out.println("negativos " + pares);
        System.out.println("positivos " + impares);
    }
}