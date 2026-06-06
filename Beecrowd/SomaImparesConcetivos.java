import java.util.Scanner;

public class SomaImparesConcetivos {
    
    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int valor;
        System.out.print(mensagem);
        valor = entrada.nextInt();
        return valor;
    }

        public static void main(String[] args) {

            int n = lerInteiro("");

            for (int i = 0; i < n; i++){

                int x = lerInteiro("");
                int y = lerInteiro("");
                int menor, maior, soma;

                menor = 0;
                maior = 0;
                soma = 0;

                if(x > y){
                    maior = x;
                    menor = y;
                }else{
                    maior = y;
                    menor = x;
                }

                menor = menor + 1;
                while(menor < maior){
                    if(menor%2 !=0){
                        soma = soma + menor;
                    }
                    menor++;
                }
                System.out.println(soma);
            }
        }
}
