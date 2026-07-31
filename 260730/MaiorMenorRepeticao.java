import java.util.Scanner;

public class MaiorMenorRepeticao{

    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int valor;
        System.out.print(mensagem);
        valor = entrada.nextInt();
        return valor;
    }

    public static void main(String args[]){
        int[] valores;
        valores = new int[6];
        int i;
        int repetidos = 0;

        for(i = 0; i<valores.length; i++){
            valores[i] = lerInteiro("Digite o valor: ");
        }

        int maior = valores[0];
        int menor = valores[0];

        for(i = 0; i<valores.length; i++){
            if(valores[i] > maior){
                maior = valores[i];
            }
            if(valores[i] <= menor){
                menor = valores[i];
            }
            if(valores[i] == valores[0]){
                repetidos++;
            }
        }
        System.out.println(maior);
        System.out.println(menor);
        System.out.println(repetidos);
    }
}