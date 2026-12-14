import java.util.Scanner;

public class Ordem {
    
    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int valor;
        System.out.print(mensagem);
        valor = entrada.nextInt();
        return valor;
    }

    public static void main(String[] args) {
        int valor1;
        int valor2;
        int valor3;
        int menor;
        int meio;
        int maior;

        valor1 = lerInteiro("Digite o valor: ");
        valor2 = lerInteiro("Digite o valor: ");
        valor3 = lerInteiro("Digite o valor: ");

        if(valor1 < valor2 && valor1 < valor3){
            menor = valor1;
            if(valor2 < valor3){
                meio = valor2;
                maior = valor3;
            }else{
                meio = valor3;
                maior = valor2;
            }
        }else if(valor2 < valor1 && valor2 < valor3){
            menor = valor2;
            if(valor1 < valor3){
                meio = valor1;
                maior = valor3;
            }else{
                meio = valor3;
                maior = valor1;
            }
        }else{
            menor = valor3;
            if(valor1 < valor2){
                meio = valor1;
                maior = valor2;
            }else{
                meio = valor2;
                maior = valor1;
            }
        }
        System.out.println(menor);
        System.out.println(meio);
        System.out.println(maior);
    }
}
