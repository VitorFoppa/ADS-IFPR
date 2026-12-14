import java.util.Scanner;

public class SeparadorEspecifico {

    public static Scanner entrada = new Scanner(System.in);

    public static char lerCaractere(String mensagem){
        char valor;
        System.out.print(mensagem);
        valor = entrada.next().charAt(0);
        return valor;
    }

    public static void mostrarVetor(int[] v, char separador){
        int i;
        for(i=0; i < v.length; i++){
            if(i == (v.length-1)){
                System.out.print(v[i]);
            }else{
                System.out.print(v[i] + "" + separador);
            }
        }

        System.out.println();
    }

    public static int[] Vetor (){
        int[] v = {1, 2, 3, 4, 5, 4, 3, 2, 1};
        return v;
    }

    public static void main(String[] args){
        mostrarVetor(Vetor(), lerCaractere("Digite o caractere separador: "));
        mostrarVetor(Vetor(), '\n');
    }
    
}
