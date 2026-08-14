import java.util.Scanner;

public class ElementosLinha {

    public static Scanner entrada = new Scanner(System.in);

    public static char lerCaractere(String mensagem){
        char valor;
        System.out.print(mensagem);
        valor = entrada.next().charAt(0);
        return valor;
    }

    public static int lerInteiro(String mensagem){
        int valor;
        System.out.print(mensagem);
        valor = entrada.nextInt();
        return valor;
    }

    public static void mostrarVetor(int[] v, char separador, int numero){
        int i;
        int contador = 0;
        for(i=0; i < v.length; i++){
            if(i == (v.length-1)){
                System.out.print(v[i]);
            }else if(contador == (numero-1)){
                System.out.print(v[i]);
            }else{
                System.out.print(v[i] + "" + separador);
            }

            contador++;

            if(numero == (contador)){
                System.out.println();
                contador = 0;
            }
        }

        System.out.println();
    }

    public static int[] Vetor (){
        int[] v = {1, 2, 3, 4, 5, 4, 3, 2, 1};
        return v;
    }

    public static void main(String[] args){
        mostrarVetor(Vetor(), lerCaractere("Digite o caractere separador: "), lerInteiro("Digite um numero: "));
    }
    
}
