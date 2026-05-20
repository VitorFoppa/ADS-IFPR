import java.util.Scanner;

public class Main79 {

    public static Scanner entrada = new Scanner(System.in);

    public static double lerDouble(String mensagem){
        double numero;
        System.out.print(mensagem);
        numero = entrada.nextDouble();
        return numero;

    }

    public static void main(String[] args) {
        
        double nota;

        nota = lerDouble("Nota do aluno: ");

        if(nota >= 9.0)
            System.out.println("Conceito A");
        else if(nota >= 7.5)
            System.out.println("Conceito B");
        else if(nota >= 6.0)
            System.out.println("Conceito C");
        else
            System.out.println("Conceito D - Reprovado");
    }
    
}
