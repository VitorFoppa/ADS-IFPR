import java.util.Scanner;

public class Ex07 {
    
    public static Scanner entrada = new Scanner(System.in);

    public static String lerString(String mensagem){
        String frase;
        System.out.print(mensagem);
        frase = entrada.nextLine();
        return frase;
    }

    public static void main(String[] args) {
        int suspeito;
        String p1, p2, p3, p4, p5;

        suspeito = 0;
        
        p1 = lerString("Telefonou para a vítima? sim ou não ");
        p2 = lerString("Esteve no local do crime? sim ou não ");
        p3 = lerString("Mora perto da vítima? sim ou não ");
        p4 = lerString("Devia para a vítima? sim ou não ");
        p5 = lerString("Já trabalhou com a vítima? sim ou não ");

        if(p1.equals("sim")){
            suspeito = suspeito + 1;
        }
        if(p2.equals("sim")){
            suspeito = suspeito +1;
        }
        if(p3.equals("sim")){
            suspeito = suspeito +1;
        }
        if(p4.equals("sim")){
            suspeito = suspeito +1;
        }
        if(p5.equals("sim")){
            suspeito = suspeito +1;
        }

        if(suspeito == 5){
            System.out.println("Assassino");
        }else if(suspeito > 2){
            System.out.println("Cumplice");
        }else if(suspeito > 1){
            System.out.println("Suspeito");
        }else{
            System.out.println("Inocente");
        }

        entrada.close();
    }
}
