import java.util.Scanner;

public class Main81 {
    
    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int valor;
        System.out.print(mensagem);
        valor = entrada.nextInt();
        return valor;
    }

    public static void main(String[] args) {
        int n1;
        int n2;
        int n3;
        int menor;
        int maior;

        menor = 0;
        maior = 0;

        n1 = lerInteiro("Digite um valor: ");
        n2 = lerInteiro("Digite um valor: ");
        n3 = lerInteiro("Digite um valor: ");


        if(n1 < n2 && n1 < n3){
            menor = n1;
            if(n2 < n3){
                maior = n3;
            }else{
                maior = n2;
            }
        }else if(n2 < n1 && n2 < n3){
            menor = n2;
            if(n1 < n3){
                maior = n3;
            }else{
                maior = n1;
            }
        }else if(n3 < n1 && n3 < n2){
            menor = n3;
            if(n1 < n2){
                maior = n2;
            }else{
                maior = n1;
            }
        }
        System.out.println(menor);
        System.out.println(maior);
    }
}
