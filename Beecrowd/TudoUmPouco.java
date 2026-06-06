import java.util.Scanner;

public class TudoUmPouco {

    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int valor;
        System.out.print(mensagem);
        valor = entrada.nextInt();
        return valor;
    }

    public static void main(String[] args) {
        int x = 0;
        int pares = 0;
        int impares = 0;
        int negativos = 0;
        int positivos = 0;

        for(int i=1; i<=5; i++){
            x = lerInteiro("");
            if(x%2 == 0){
                pares++;
            }else{
                impares++;
            }
            if(x < 0){
                negativos++;
            }
            if(x > 0){
                positivos++;
            }
        }

        System.out.println(pares + " valor(es) par(es)");
        System.out.println(impares + " valor(es) impar(es)");
        System.out.println(positivos + " valor(es) positivo(s)");
        System.out.println(negativos + " valor(es) negativo(s)");
    }
}
