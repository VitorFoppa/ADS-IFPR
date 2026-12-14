import java.util.Scanner;

public class Ex04 {
    
    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int valor;
        System.out.print(mensagem);
        valor = entrada.nextInt();
        return valor;
    }

    public static void main(String[] args) {
        int valor;
        int n100, n50, n20, n10, n5, n1;

        valor = lerInteiro("Digite o valor: ");

        if(valor > 1 && valor < 601){
            
        n100 = valor / 100;
        valor = valor % 100;

        n50 = valor / 50;
        valor = valor % 50;

        n20 = valor / 20;
        valor = valor % 20;

        n10 = valor / 10;
        valor = valor % 10;

        n5 = valor / 5;
        valor = valor % 5;

        n1 = valor;

        
            if(n100 > 0){
                if(n100 == 1){
                    System.out.println("1 nota de 100,00");
                }else{
                    System.out.println(n100 + " notas de 100,00");
                }
            }
            if(n50 > 0){
                if(n50 == 1){
                    System.out.println("1 nota de 50,00");
                }else{
                    System.out.println(n50 + " notas de 50,00");
                }
            }
            if(n20 > 0){
                if(n20 == 1){
                    System.out.println("1 nota de 20,00");
                }else{
                    System.out.println(n20 + " notas de 20,00");
                }
            }
            if(n10 > 0){
                if(n10 == 1){
                    System.out.println("1 nota de 10,00");
                }else{
                    System.out.println(n10 + " notas de 10,00");
                }
            }
            if(n5 > 0){
                if(n5 == 1){
                    System.out.println("1 nota de 5,00");
                }else{
                    System.out.println(n5 + " notas de 5,00");
                }
            }
            if(n1 > 0){
                if(n1 == 1){
                    System.out.println("1 nota de 1,00");
                }else{
                    System.out.println(n1 + " notas de 1,00");
                }
            }
        }else{
            System.out.println("Valor invalido");
        }
        entrada.close();
    }
}
