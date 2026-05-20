import java.util.Scanner;

public class Eleicao2 {

    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int valor;
        System.out.print(mensagem);
        valor = entrada.nextInt();
        return valor;
    }

    public static void main(String[] args) {
        int x, y, i, z;

        x = 0;
        y = 0;
        i = 1;
        z = 0;

        while(i <= 152){
            z = lerInteiro("Digite o numero do candidato: ");
            if(z == 1){
                x = x + 1; 
                i = i + 1;           
            }
            if(z == 2){
                y = y + 1;
                i = i + 1;
            }
        }
        System.out.println("Candidato 1: "+ x);
        System.out.println("Candidato 2: "+ y);
        
        if(x > y){
            System.out.println("Candidato 1 ganhou");
        }else if(y > x){
            System.out.println("Candidato 2 ganhou");
        }else{
            System.out.println("Empatou");
        }
    }
}