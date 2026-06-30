import java.util.Scanner;

public class Ex08 {

    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int valor;
        System.out.print(mensagem);
        valor = entrada.nextInt();
        return valor;
    }

    public static void main(String[] args) {
        int n = lerInteiro("Digite um numero: ");

        //laço das linhas
        for (int i = 0; i < n; i++) {

            //laço das colunas
            for (int j = 0; j < n; j++) {

                int cima = i; //distancia ate a parte de cima
                int esquerda = j; //distancia ate a parte da esquerda
                int baixo = (n - i) - 1; //distancia ate a parte de baixo
                int direita = (n - j) - 1; //distancia ate a parte da direita

                int menor = cima; //a menor distancia e a de cima

                if (esquerda < menor) { // Verifica se a distância da esquerda é menor
                    menor = esquerda;
                }

                if (baixo < menor) { // Verifica se a distância de baixo é menor
                    menor = baixo;
                }

                if (direita < menor) { // Verifica se a distância da direita é menor
                    menor = direita;
                }

                System.out.print(menor + 1 + " ");//adiciona 1
            }

            System.out.println();  //quebra de  linha
        }
    }
}