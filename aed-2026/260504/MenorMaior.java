import java.util.Scanner;

public class MenorMaior {

    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int valor;
        System.out.print(mensagem);
        valor = entrada.nextInt();
        return valor;
    }

    public static void main(String[] args) {
        int i, x, maior, menor;

        i = 1;
        x = 0;
        maior = 0;
        menor = 1000;

        while(i <= 5){
            x = lerInteiro("Digite um valor: ");
            if(x < menor){
                menor = x;
            }
            if(x > maior){
                maior = x;
            }
            i = i + 1;
        }
        System.out.println("maior " + maior);
        System.out.println("menor " + menor);
    }
}