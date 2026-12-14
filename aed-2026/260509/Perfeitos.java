import java.util.Scanner;

public class Perfeitos {

    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiroNaoNegativo(String mensagem){
        int valor_inteiro;
        do{
            System.out.print(mensagem);
            valor_inteiro = entrada.nextInt();
        }while(valor_inteiro < 0);

        return valor_inteiro;
    }

    public static int lerInteiroPositivo(String mensagem){
        int valor_inteiro;
        do{
            System.out.print(mensagem);
            valor_inteiro = entrada.nextInt();
        }while(valor_inteiro <= 0);

        return valor_inteiro;
    }


      public static void main(String[] args) {
        int i, x, z;

        x = lerInteiroPositivo("DIgite um numero: ");
        i = 1;
        z = 0;

        do{
            if(x % i == 0){
                z = z + i;
            }
            i++;
                }while(i <= x);
        
        if(x+x == z){
            System.out.println("verdadeiro");
        }else{
            System.out.println("falso");
        }
      }
    }
