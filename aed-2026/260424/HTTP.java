import java.util.Scanner;

public class HTTP{
    
    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int valor;
        System.out.print(mensagem);
        valor = entrada.nextInt();
        return valor;
    }

    public static void main(String[] args) {
        int valor;

        valor = lerInteiro("Digite o numero: ");

        switch(valor){
            case 200:
                System.out.println("OK");
                break;
            case 201:
                System.out.println("Criado");
                break;
            case 301:
                System.out.println("Movido permanentemente");
                break;
            case 302:
                System.out.println("Redirecionado temporariamente");
                break;
            case 400:
                System.out.println("Requisição inválida");
                break;
            case 401:
                System.out.println("Não autorizado");
                break;
            case 403:
                System.out.println("Proibido");
                break;
            case 404:
                System.out.println("Não encontrado");
                break;
            case 500:
                System.out.println("Erro interno do servidor");
                break;
            case 503:
                System.out.println("Serviço indisponível");
                break;
            default:
                System.out.println("Valor não identificado");
        }
    }
}