import java.util.Scanner;

public class ImparesConsecutivos {
    
    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int valor;
        System.out.print(mensagem);
        valor = entrada.nextInt();
        return valor;
    }

    public static void main(String[] args) {
        int linhas = lerInteiro("");

        for(int i=1; i<=linhas; i++){
            int a = lerInteiro("");
            int b = lerInteiro("");
            int menor, maior, soma;

            menor = 0;
            maior = 0;
            soma = 0;

            if(a > b){
                maior = a;
                menor = b;
            }else{
                maior = b;
                menor = a;
            }
            
            menor = menor + 1;
            while(maior > menor){
                if(menor%2 != 0){
                    soma = soma + menor;
                }
                menor++;
            }
            System.out.println(soma);
        }
    }
}
