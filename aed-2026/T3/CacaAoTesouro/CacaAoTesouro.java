import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class CacaAoTesouro{
    public static void lerArquivo(){
        try {
            FileReader arquivo = new FileReader("mapa_7x9_a.txt");
            Scanner entrada = new Scanner(arquivo);

            System.out.println("Caminho percorrido:");

            int linhas = entrada.nextInt();
            int colunas = entrada.nextInt();

            int linhaInicial = entrada.nextInt();
            int colunaInicial = entrada.nextInt();

            int[][] MatrizLinha = new int[linhas][colunas];
            int[][] MatrizColuna = new int[linhas][colunas];

            for (int i = 0; i < linhas; i++) {
                for (int j = 0; j < colunas; j++) {
                    //salva cada dado separadamente, mas com a mesma referencia i,j.
                    MatrizLinha[i][j] = entrada.nextInt(); 
                    MatrizColuna[i][j] = entrada.nextInt();
                }
            }

            //matriz de inteiros vazia (tudo é 0).
            int[][] percorrido = new int[linhas][colunas];

            int linhaAtual = linhaInicial;
            int colunaAtual = colunaInicial;

            while(percorrido[linhaAtual][colunaAtual] != 1){

                percorrido[linhaAtual][colunaAtual] = 1;

                System.out.println(linhaAtual + "," + colunaAtual);

                //define o proximo local para ir.
                int proxLinha = MatrizLinha[linhaAtual][colunaAtual];
                int proxColuna = MatrizColuna[linhaAtual][colunaAtual];

                linhaAtual = proxLinha;
                colunaAtual = proxColuna;
            }

            System.out.println("O tesouro esta na coordenada " + linhaAtual + "," + colunaAtual);


            entrada.close();

        }catch (IOException e) {
            System.err.println("Erro ao manipular o arquivo");
        }
    }

    public static void main(String[] args){
        lerArquivo();
    }
}