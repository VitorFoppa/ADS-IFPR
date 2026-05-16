import java.util.Scanner;

public class Peso {
    
    public static Scanner entrada = new Scanner(System.in);

    public static String lerString(String mensagem){
        String frase;
        System.out.print(mensagem);
        frase = entrada.nextLine();
        return frase;
    }

    public static double lerDouble(String mensagem){
        double valor;
        System.out.print(mensagem);
        valor = entrada.nextDouble();
        return valor;
    }

    public static void main(String[] args){
        String sexo;
        double altura;
        double n1;
        double n2;
        double total;
        
        sexo = lerString("Escolha o sexo(M ou F):");
        altura = lerDouble("Digite a sua altura: ");

        if(sexo.equalsIgnoreCase("M")){
            n1 = 72.7;
            n2 = 58;
        }else{
            n1 = 62.1;
            n2 = 44;
        }

        total = (n1*altura)-n2;

        System.out.println(total);
    }
}
