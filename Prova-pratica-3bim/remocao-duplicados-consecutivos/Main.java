// ==SUBMIT==
// PROBLEM_ID=15
// LANG=java
// LIST_PROBLEM_ID=15
// ==SUBMIT==

import java.util.Scanner;

public class Main {

    public static String removerDuplicados(String s) {
        // TODO: implemente a remoção de duplicados consecutivos aqui
        
        //Variáveis
        String palavra = "";
        
        //Processamento
        for(int i = 0; i<s.length(); i++){
            if(i == 0){
                palavra = palavra + s.charAt(0);
            } else{
                if(s.charAt(i) != s.charAt(i-1)){
                    palavra = palavra + s.charAt(i);
                }
            }
        }
        
        //Retorno
        return palavra;
    }

    public static void main(String[] args) {
        // Variáveis
        Scanner entrada;
        String s, resultado;

        // Entrada
        entrada = new Scanner(System.in);
        s = entrada.nextLine();

        // Processamento
        resultado = removerDuplicados(s);

        // Saída
        System.out.println(resultado);
    }
}
