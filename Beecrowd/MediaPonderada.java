import java.util.Scanner;

public class MediaPonderada {
    
    public static Scanner entrada = new Scanner(System.in);

    public static double lerInteiro(String mensagem){
        double valor;
        System.out.print(mensagem);
        valor = entrada.nextDouble();
        return valor;
    }

    public static void main(String[] args) {
        double linhas = lerInteiro("");

        for(int i=1; i<=linhas; i++){
                double a = lerInteiro("");
                double b = lerInteiro("");
                double c = lerInteiro("");

                double media = ((a * 2) + (b * 3) + (c * 5)) / 10;

                System.out.printf("%.1f%n", media);
            }
        }
    }

