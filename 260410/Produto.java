import java.util.Scanner;

public class Produto {
    
    public static Scanner entrada = new Scanner(System.in);

    public static double lerDouble(String mensagem){
        double valor;
        System.out.print(mensagem);
        valor = entrada.nextDouble();
        return valor;
    }

    public static void main(String[] args) {
        double valor;

        valor = lerDouble("Insira o valor: ");

        if(valor < 200){
            System.out.println(valor*1.45);
        }else{
            System.out.println(valor*1.51);
        }
    }
}
