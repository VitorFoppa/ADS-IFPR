import java.util.Scanner;

public class Nadador {
    
    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int valor;
        System.out.print(mensagem);
        valor = entrada.nextInt();
        return valor;
    }

    public static void main(String[] args) {
        int idade;

        idade = lerInteiro("Digite a sua idade: ");

        if(idade >= 18){
            System.out.println("Voce esta na categoria adulto");
        }else if(idade >= 14 && idade < 18){
            System.out.println("Voce esta na categoria Juvenil");
        }else if(idade >= 9 && idade < 14){
            System.out.println("Voce esta na categoria Infantil");
        }else{
            System.out.println("Voce esta na categoria Mirim");
        }
    }
}
