import java.util.Scanner;

public class Notas {
    
    public static Scanner entrada = new Scanner(System.in);

    public static double lerDouble(String mensagem){
        double valor;
        System.out.print(mensagem);
        valor = entrada.nextDouble();
        return valor;
    }

    public static void main(String[] args) {
        double n1, n2, n3, soma, media;

        n1 = lerDouble("Digite uma nota: ");
        n2 = lerDouble("Digite uma nota: ");
        n3 = lerDouble("Digite uma nota: ");

        soma = n1+n2+n3;
        media = soma / 3;

        if(media >= 7){
            System.out.println("Aprovado");
        }else{
            System.out.println("Reprovado");
        }
    }
}
