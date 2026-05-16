import java.util.Scanner;

public class Cinco {
    
    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int valor;
        System.out.print(mensagem);
        valor = entrada.nextInt();
        return valor;
    }

    public static void main(String[] args){

        int n1;
        int n2;
        int n3;
        int n4;
        int n5;
        int temp;

        n1 = lerInteiro("Digite o valor: ");
        n2 = lerInteiro("Digite o valor: ");
        n3 = lerInteiro("Digite o valor: ");
        n4 = lerInteiro("Digite o valor: ");
        n5 = lerInteiro("Digite o valor: ");

        if (n1 > n2) { temp = n1; n1 = n2; n2 = temp; }
        if (n1 > n3) { temp = n1; n1 = n3; n3 = temp; }
        if (n1 > n4) { temp = n1; n1 = n4; n4 = temp; }
        if (n1 > n5) { temp = n1; n1 = n5; n5 = temp; }

        if (n2 > n3) { temp = n2; n2 = n3; n3 = temp; }
        if (n2 > n4) { temp = n2; n2 = n4; n4 = temp; }
        if (n2 > n5) { temp = n2; n2 = n5; n5 = temp; }

        if (n3 > n4) { temp = n3; n3 = n4; n4 = temp; }
        if (n3 > n5) { temp = n3; n3 = n5; n5 = temp; }

        if (n4 > n5) { temp = n4; n4 = n5; n5 = temp; }

        System.out.println(n1);
        System.out.println(n2);
        System.out.println(n3);
        System.out.println(n4);
        System.out.println(n5);

        entrada.close();
    }
}