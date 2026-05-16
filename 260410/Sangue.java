import java.util.Scanner;

public class Sangue {
    
    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int idade;
        System.out.print(mensagem);
        idade = entrada.nextInt();
        return idade;
    }

    public static void main(String[] args) {
        int idade;

        idade = lerInteiro("Digite a sua idade: ");

        if(idade > 17 && idade < 67){
            System.out.println("Pode ser doador de sangue");
        }else{
            System.out.println("Não pode ser doador de sangue");
        }
        entrada.close();
    }
}
