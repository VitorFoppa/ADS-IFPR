import java.util.Scanner;

public class divisao {
    
    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int valor;
        System.out.print(mensagem);
        valor = entrada.nextInt();
        return valor;
    }

    public static void main(String[] args) {
        int valor;

        valor = lerInteiro("Digite um valor: ");

        if (valor % 10 == 0){
            System.out.println(valor + " é divisivel por 10.");
        }else if (valor % 5 == 0){
            System.out.println(valor + " é divisivel por 5.");
        }else if (valor % 2 == 0){
            System.out.println(valor + " é divisivel por 2.");
        }else{
            System.out.println(valor + " Não é divisivel por 10, 5 e 2.");
        }
        
        entrada.close();
    }
}
