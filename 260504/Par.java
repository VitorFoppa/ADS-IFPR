import java.util.Scanner;

public class Par{

    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int valor;
        System.out.print(mensagem);
        valor = entrada.nextInt();
        return valor;
    }

    public static void main(String[] args) {
        int x, z;
        int i;

        i = 1;
        z = 0;
        x = 0;
        x = lerInteiro("Digite um valor: ");
        
        while(i <= x){
            if(i % 2 == 0){
                z = z + i;
            }else{
                x = x + 1;
            }
            i = i + 1;
            
        }
        System.out.println(z);
    }
}