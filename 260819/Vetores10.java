import java.util.Scanner;

public class Vetores10 {

    public static void main(String[] args) {
        
        String nome = "banana";
        String outro_nome = "banana";

        System.out.println(nome);
        System.out.println(outro_nome);

        System.out.println(nome == outro_nome);

        int[] vetor_a = {1, 2, 3};
        int[] vetor_b = {1, 2, 3};

        System.out.println(vetor_a == vetor_b);

        System.out.println(nome.charAt(0));
        System.out.println(nome.length());


        for(int i=0; i<nome.length(); i++){
            System.out.println(nome.charAt(i));
        }


        System.out.println(nome.toUpperCase());
        System.out.println(nome.substring(0,3));

        nome.equals(outro_nome);

    }
    
}
