import java.util.Scanner;

public class Ordenacao {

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
        int[] valores2;
        valores2 = new int[10];
        int i;
        int esquerda = 0;
        int direita = 9;

        for(i = 0; i<valores.length; i++){
            valores[i] = lerInteiro("Digite o valor: ");
        }

        for(i = 0; i<valores.length; i++){
            if(valores[i] % 2 == 0){
                valores2[esquerda] = valores[i];
                esquerda++;
            }else if(valores[i] % 2 != 0){
                valores2[direita] = valores[i];
                direita--;
            }
        }

        for(i = 0; i<valores2.length; i++){
            System.out.print(valores2[i] + " ");
        }

    }
}