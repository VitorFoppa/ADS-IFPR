import java.util.Scanner;

public class MaiorPosicao {
    
    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int valor;
        System.out.print(mensagem);
        valor = entrada.nextInt();
        return valor;
    }

    public static void main(String[] args) {

        int maior = 0;
        int posicao = 0;

        for(int i=1; i<=100; i++){
            int valores = lerInteiro("");
            if(valores > maior){
                maior = valores;
                posicao = i;
            }
        }
        System.out.println(maior);
        System.out.println(posicao);
    }
}
