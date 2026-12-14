import java.util.Scanner;

public class estacao {
    
    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int numero;
        System.out.print(mensagem);
        numero = entrada.nextInt();
        return numero;
    }

    public static void main(String[] args) {
        int mes;

        mes = lerInteiro("Digite o mes: ");

        if(mes > 2 && mes <= 4){
            System.out.println("Outono");
        }else if(mes >= 5 && mes <= 7){
            System.out.println("Inverno");
        }else if(mes >= 8 && mes <= 10){
            System.out.println("Primavera");
        }else{
            System.out.println("Verão");
        }
        entrada.close();
    }
}