import java.util.Scanner;

public class Lesmas{

    public static Scanner entrada = new Scanner(System.in);
 
    public static int LerInteiro(String mensagem){
        System.out.print(mensagem);
        return entrada.nextInt();
    }

    public static void main(String[] args){
        int n_lesma, v_lesma, n1, n2, n3;

        n1=0;
        n2=0;
        n3=0;

        n_lesma = LerInteiro("Digite a quantidade de lesmas: ");

        for (int i = 0; i < n_lesma; i++) {
            v_lesma = LerInteiro(" Insira a velocidade da lesma: ");
            if(v_lesma<10){
                n1++;
            }else if(v_lesma<20){
                n2++;
            }else{
                n3++;
            }
        }

        if(n3!=0){
            System.out.println("3");
        }else if(n2!=0){
            System.out.println("2");
        }else if(n1!=0){
            System.out.println("1");
        }
    }
}