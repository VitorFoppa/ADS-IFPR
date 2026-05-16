import java.util.Scanner;

public class Calendario {
    
    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int valor;
        System.out.print(mensagem);
        valor = entrada.nextInt();
        return valor;
    }

    public static void main(String[] args) {
        int mes, ano;

        mes = lerInteiro("Insira um mes: ");
        ano = lerInteiro("Insira um ano: ");

        switch(mes){
            case 1:
                System.out.println("31");
                break;
            case 2:
                if(ano % 400 == 0){
                    System.out.println("29");
                }else if(ano % 4 == 0){
                    if(ano % 10 != 0){
                        System.out.println("29");
                    }else{
                        System.out.println("28");
                    }
                }else{
                    System.out.println("28");
                }
                break;
            case 3:
                System.out.println("31");
                break;
            case 4:
                System.out.println("30");
                break;
            case 5:
                System.out.println("31");
                break;
            case 6:
                System.out.println("30");
                break;
            case 7:
                System.out.println("31");
                break;
            case 8:
                System.out.println("31");
                break;
            case 9:
                System.out.println("30");
                break;
            case 10:
                System.out.println("31");
                break;
            case 11:
                System.out.println("30");
                break;
            case 12:
                System.out.println("31");
                break;
           
        }
    }
}