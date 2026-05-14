import java.util.Scanner;

public class Repeticao{

    public static Scanner entrada = new Scanner(System.in);
 
    public static int LerInteiro(String mensagem){
        System.out.print(mensagem);
        return entrada.nextInt();
    }

    public static void main(String[] args){
        int i, x, k, z, y, c;

        c = LerInteiro("Digite um numero: ");
        k = 0;
        z = c;
        y = 1;
        c = c - 1;

        while(k < c){
            for(i=0; i<z; i++){
                System.out.print(" - ");
            }
            for(x=0; x<y; x++){
                System.out.print(" * ");
            }
            for(i=0; i<z; i++){
                System.out.print(" - ");
            }
            System.out.println();
            z--;
            y = y + 2;
            k++;
        }
    }
}