import java.util.Scanner;

public class Pesquisa {

    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int valor;
        System.out.print(mensagem);
        valor = entrada.nextInt();
        return valor;
    }

    public static char lerCaractere(String mensagem){
        char valor;
        System.out.print(mensagem);
        valor = entrada.next().charAt(0);
        return valor;
    }

    public static void main(String[] args) {
        int idade, maiores, superior, tecnico;
        char formacao;

        idade = 1;
        maiores = 0;
        superior = 0;
        tecnico = 0;

        while(idade != 0){
            idade = lerInteiro("Digite a idade: ");
                if(idade != 0){
                    formacao = lerCaractere("Digite a formação, S ou T: ");
                    if(idade >= 18 && idade <= 35){
                        maiores = maiores + 1;
                    }
                    if(formacao == 'S'){
                        superior = superior + 1;
                    }
                    if(formacao == 'T'){
                        tecnico = tecnico + 1;
                    }
                }
            
        }
        System.out.println("Tecnico: " + tecnico);
        System.out.println("Superior: " + superior);
        System.out.println("Entre 18 e 35 anos: " + maiores);
    }
}