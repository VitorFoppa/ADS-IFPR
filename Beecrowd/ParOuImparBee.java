import java.util.Scanner;

public class ParOuImparBee {
    
    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int valor;
        System.out.print(mensagem);
        valor = entrada.nextInt();
        return valor;
    }

    public static void main(String[] args) {
        int x = lerInteiro("");
        int z = 0;

        if(x < 10000){
            for(int i=1; i<=x; i++){
                z = lerInteiro("");
                if(z == 0){
                    System.out.println("NULL");
                }else if(z%2 == 0){
                    if(z > 0){
                        System.out.println("EVEN POSITIVE");
                    }else{
                        System.out.println("EVEN NEGATIVE");
                    }
                }else{
                    if(z > 0){
                        System.out.println("ODD POSITIVE");
                    }else{
                        System.out.println("ODD NEGATIVE");
                    }
                }
            }
        }
    }
}
