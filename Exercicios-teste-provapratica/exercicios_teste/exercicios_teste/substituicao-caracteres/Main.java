// ==SUBMIT==
// PROBLEM_ID=11
// LANG=java
// LIST_PROBLEM_ID=11
// ==SUBMIT==

import java.util.Scanner;

public class Main {

    public static String substituir(String s, char antigo, char novo) {
        String palavra = "";
        
        for(int i = 0; i<s.length(); i++){
            if(s.charAt(i) == antigo){
                palavra = palavra + novo;
            }else{
                palavra = palavra + s.charAt(i);
            }
        }
        return palavra;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();
        char antigo = sc.nextLine().charAt(0);
        char novo = sc.nextLine().charAt(0);

        String resultado = substituir(s, antigo, novo);

        System.out.println(resultado);
    }
}
