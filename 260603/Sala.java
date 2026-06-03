import java.util.Scanner;

public class Sala {

    public static Scanner entrada = new Scanner(System.in);

    public static char lerCaracter(String mensagem){ 
        char caractere;
        System.out.println(mensagem);
        caractere = entrada.next().charAt(0);
        return caractere;
    }

    public static void linha(){
        System.out.println("===========");
    }

    public static String situacao(char conceito){
        boolean aprovado = true;

        if(conceito == 'D' || conceito == 'd'){ 
            aprovado = false;
        }

        if(aprovado){
            return "Aprovado";
        }else{
            return "Reprovado";
        }
    }

    public static void cabecalho(String nome, String sobrenome){
        linha();
        System.out.println(nome + " " + sobrenome);
        linha();
    }

    public static void rodape(){
        linha();
    }

    public static int soma(int a, int b){
        int valor_soma;
        valor_soma = a + b;
        return valor_soma;
    }
    
    
    public static void main(String[] args) {

        char conceito_aluno;
        conceito_aluno = lerCaracter("Ente com o conceit obtido: ");
        
        cabecalho("Vitor", "Foppa");

        System.out.println(soma(10, 6));

        rodape();

        System.out.println("Situação: " + situacao(conceito_aluno));

        rodape();

    }

}