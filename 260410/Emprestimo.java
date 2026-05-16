import java.util.Scanner;

public class Emprestimo {
    
    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int valor;
        System.out.print(mensagem);
        valor = entrada.nextInt();
        return valor;
    }

    public static double lerDouble(String mensagem){
        double valor;
        System.out.print(mensagem);
        valor = entrada.nextDouble();
        return valor;
    }

    public static void main(String[] args) {
        double salario, emprestimo, limite, parcela;
        int prestacao;

        salario = lerDouble("Digite o salario: ");
        emprestimo = lerDouble("Digite o valor do imprestimo: ");
        prestacao = lerInteiro("Digite quantas prestações: ");

        limite = salario * 0.3;
        parcela = emprestimo / prestacao;

        if(salario > 0 && emprestimo > 0 && prestacao > 0){
            if(parcela < limite){
                System.out.println("Emprestimo concedido.");
            }else{
                System.out.println("Limite superado, emprestimo não concedido");
            }
        }else{
            System.out.println("Valores igual a 0");
        }
        entrada.close();
    }
}
