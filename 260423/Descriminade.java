import java.util.Scanner;

public class Descriminade{
    
    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int valor;
        System.out.print(mensagem);
        valor = entrada.nextInt();
        return valor;
    }

    public static void main(String[] args) {
        int valora, valorb, valorc;
        double delta;

        valora = lerInteiro("Digite o valor a: ");
        valorb = lerInteiro("Digite o valor b: ");
        valorc = lerInteiro("Digite o valor c: ");

        delta = Math.pow(valorb, 2) - 4*valora*valorc;

        if(delta == 0){
            System.out.println("Uma raiz real (raízes iguais)");
        }else if(delta > 0){
            System.out.println("Duas raízes reais distintas");
        }else{
            System.out.println("Sem raízes reais");
        }
        entrada.close();
    }
}