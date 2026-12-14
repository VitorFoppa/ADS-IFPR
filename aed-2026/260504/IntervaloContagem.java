import java.util.Scanner;

public class IntervaloContagem {

    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int valor;
        System.out.print(mensagem);
        valor = entrada.nextInt();
        return valor;
    }

    public static void main(String[] args) {
        int numeros, i, x, pares, impares, cinquenta;

        numeros = 0;
        numeros = lerInteiro("Digite quantos numeros quer: ");

        i = 1;
        x = 0;
        pares = 0;
        impares = 0;
        cinquenta = 0;

        while(i <= numeros){
            x = lerInteiro("Digite um valor: ");
            if(x < 25){
                pares = pares + 1;
            }else if(x < 50){
                impares = impares + 1;
            }else{
                cinquenta = cinquenta + 1;
            }
            i = i + 1;
        }
        System.out.println("0 a 25 " + pares);
        System.out.println("25 a 50 " + impares);
        System.out.println("acima 50 " + cinquenta);
    }
}