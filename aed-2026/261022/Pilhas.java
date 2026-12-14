

import java.util.Scanner;
import java.util.Stack;

public class Pilhas {

    public static Scanner entrada = new Scanner(System.in);

    public static int converterStringParaInteiro(String token){
        int valor;
        return valor = Integer.parseInt(token);
        
    }

    public static void main(String[] args){
        Stack<Integer> pilha = new Stack<>();
        pilha.push(10);
        pilha.push(4);
        pilha.push(150);
        pilha.push(10);
        pilha.push(4);
        pilha.push(150);

        pilha.pop();

        int valor = pilha.pop();

        System.out.println(pilha);

        System.out.println(valor + " retirado");

        while(! pilha.isEmpty()){
            valor = pilha.pop();

            System.out.println(pilha);

            System.out.println(valor + " retirado");

        }
        
        int op1, op2;
        int res = 0;
        String expressão;
        System.out.println("Entre com a expressão: ");
        expressão = entrada.nextLine();
        System.out.println(expressão);

        String[] tokens;
        tokens = expressão.split(" ");
        for (int i = 0; i<tokens.length; i++ ){
            System.out.println(tokens[i]);

            if(!tokens[i].equals("+") && !tokens[i].equals("-") && !tokens[i].equals("*")){
                valor = Integer.parseInt(tokens[i]);
                pilha.push(valor);
            }else{
                
                op1 = pilha.pop();
                op2 = pilha.pop();
                if(tokens[i].equals("+")){
                    res = op1 + op2;
                }
                if(tokens[i].equals("-")){
                    res = op2 - op1;
                }
                if(tokens[i].equals("*")){
                    res = op1 * op2;
                }

                pilha.push(res);
                
            }
        }

        

        if (pilha.size() == 1) {
            System.out.println("Resultado: " + pilha.pop());
        } else {
            System.out.println("Expressão incorreta");
        }

        System.out.println(Character.isDigit('0'));


    }
    
}
