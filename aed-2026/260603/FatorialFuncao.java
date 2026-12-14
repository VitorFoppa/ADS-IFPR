import java.util.Scanner;

public class FatorialFuncao {
    
    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int valor;
        System.out.print(mensagem);
        valor = entrada.nextInt();
        return valor;
    }

    public static int fatorial(int n){
        int acumulador=1;
        int i;
        for(i=1; i<=n; i++){
            acumulador = acumulador * i;
        }
        return acumulador;
    }

    public static void main(String[] args){
        
        int valor;
        valor = lerInteiro("Digite um valor: ");
        System.out.println(fatorial(valor));
        
    }
}
