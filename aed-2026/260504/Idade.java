import java.util.Scanner;

public class Idade {

    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int valor;
        System.out.print(mensagem);
        valor = entrada.nextInt();
        return valor;
    }

    public static void main(String[] args) {
        int entrada, pessoas, menor, maior;
        double total;

        entrada = 1;
        pessoas = 0;
        total = 0;
        menor = 2000;
        maior = 0;
       
        entrada = lerInteiro("Digite a idade: ");

        while(entrada > 0){
            pessoas = pessoas + 1;
            total = total + entrada;
            if(entrada < menor){
                menor = entrada;
            }
            if(entrada > maior){
                maior = entrada;
            }
            entrada = lerInteiro("Digite a idade: ");
        }
        System.out.println("Pessoas: "+ pessoas);
        System.out.println("Media: " + (total / pessoas));
        System.out.println("Menor: " + menor);
        System.out.println("Maior: " + maior);
    }
}