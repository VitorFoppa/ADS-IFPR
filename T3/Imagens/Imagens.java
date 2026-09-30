import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class Imagens {

    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int valor_inteiro;
        System.out.print(mensagem);
        valor_inteiro = entrada.nextInt();
        return valor_inteiro;
    }

    public static void lerArquivo(int imagem, int rotacao){
        try {
            FileReader arquivo;
            String nomeArquivo;

            if(imagem == 1){
                arquivo = new FileReader("mapa.pbm");
                nomeArquivo = "mapa.pbm";
            }else if(imagem == 2){
                arquivo = new FileReader("dino.pgm");
                nomeArquivo = "dino.pgm";
            }else if(imagem == 3){
                arquivo = new FileReader("bella.ppm");
                nomeArquivo = "bella.ppm";
            }else if(imagem == 4){
                arquivo = new FileReader("Agnes.ppm");
                nomeArquivo = "Agnes.ppm";
            }else{
                System.out.println("Imagem não encontrada");
                return;
            }

            Scanner entrada = new Scanner(arquivo);

            String formato = entrada.next();
            int largura = entrada.nextInt();
            int altura = entrada.nextInt();
            
            int maximo;

            //tamanho maximo 
            switch (formato.toUpperCase()) {
                case "P1":
                    maximo = 255;
                    break;
                case "P2":
                case "P3":
                    maximo = entrada.nextInt();
                    break;
                default :
                    maximo = 255;
            }

            int quantidadePixels = largura * altura;

            int[] primeiro = new int[quantidadePixels];
            int[] segundo = new int[quantidadePixels];
            int[] terceiro = new int[quantidadePixels];

            for (int i = 0; i < quantidadePixels; i++) {

                if (imagem == 1) {
                    primeiro[i] = entrada.nextInt();
                    segundo[i] = 0;
                    terceiro[i] = 0;

                } else if (imagem == 2) {
                    primeiro[i] = entrada.nextInt();
                    segundo[i] = 0;
                    terceiro[i] = 0;

                } else if (imagem == 3) {
                    primeiro[i] = entrada.nextInt();
                    segundo[i] = entrada.nextInt();
                    terceiro[i] = entrada.nextInt();

                } else if (imagem == 4) {
                    primeiro[i] = entrada.nextInt();
                    segundo[i] = entrada.nextInt();
                    terceiro[i] = entrada.nextInt();
                }
            }

            String sufixo = "";
            //definição por causa da rotação de 90.
            int larguraFinal = largura;
            int alturaFinal = altura;

            if (rotacao == 1) {
                rotacionar90(primeiro, segundo, terceiro, largura, altura);
                sufixo = "rotacionado90";
                larguraFinal = altura;
                alturaFinal = largura;
            } else if (rotacao == 2) {
                espelharHorizontal(primeiro, segundo, terceiro, largura, altura);
                sufixo = "espelhado_horizontal";
            } else if (rotacao == 3) {
                espelharVertical(primeiro, segundo, terceiro, largura, altura);
                sufixo = "espelhado_vertical";
            } else {
                System.out.println("Comando não encontrado, tente novamente!");
                entrada.close();
                return;
            }

            salvarArquivo(nomeArquivo, sufixo, formato, larguraFinal, alturaFinal, maximo, imagem, primeiro, segundo, terceiro);

            entrada.close();

        }catch (IOException e) {
            System.err.println("Erro ao manipular o arquivo");
        }
    }

    public static void salvarArquivo(String nomeOriginal, String sufixo, String formato, int largura, int altura, int maximo, int imagem, int[] primeiro, int[] segundo, int[] terceiro) {
        int pontoIndex = nomeOriginal.lastIndexOf('.'); //acha a ultima posição antes do ponto para o formato
        String nomeBase = nomeOriginal.substring(0, pontoIndex); //recorta o texto do nome(0 ate o .)
        String extensao = nomeOriginal.substring(pontoIndex); //copia o formato(. ate o final)
        
        String nomeNovo = nomeBase + "_" + sufixo + extensao;

        try (PrintWriter writer = new PrintWriter(new FileWriter(nomeNovo))) {
            writer.println(formato);
            writer.println(largura + " " + altura);
            
            boolean precisaMaximo = true;
            switch (formato.toUpperCase()) {
                case "P1":
                case "P4":
                    precisaMaximo = false;
                    break;
            }
            if (precisaMaximo) {
                writer.println(maximo);
            }

            int totalPixels = largura * altura;

            for (int i = 0; i < totalPixels; i++) {
                if (imagem == 1) {
                    writer.println(primeiro[i]);

                } else if (imagem == 2) {
                    writer.println(primeiro[i]);

                } else if (imagem == 3) {
                    writer.println(primeiro[i] + " " + segundo[i] + " " + terceiro[i]);
                

                }else if (imagem == 4) {
                    writer.println(primeiro[i] + " " + segundo[i] + " " + terceiro[i]);
                }
            }
            System.out.println("Arquivo gerado com sucesso: " + nomeNovo);

        }catch (IOException e) {
            System.err.println("Erro ao manipular o arquivo");
        }
    }


    public static void rotacionar90(int[] primeiro, int[] segundo, int[] terceiro, int largura, int altura) {

        int[] novoPrimeiro = new int[primeiro.length];
        int[] novoSegundo = new int[segundo.length];
        int[] novoTerceiro = new int[terceiro.length];

        int acumulador = altura - 1;

        for (int linha = 0; linha < altura; linha++) {
            for (int coluna = 0; coluna < largura; coluna++) {

                int antigo = linha * largura + coluna; //cria um indice com base na matriz.

                int novaLinha = coluna; //troca a linha pela coluna.
                int novaColuna = acumulador; //troca a coluna pelo acumulador decrecente.

                int novo = novaLinha * altura + novaColuna; //atualiza o indice com os valores rotacionados.

                novoPrimeiro[novo] = primeiro[antigo];
                novoSegundo[novo] = segundo[antigo];
                novoTerceiro[novo] = terceiro[antigo];
            }

            acumulador--;
        }


        //reconstroe os vetores dos pixeis com os novos valores.
        for (int i = 0; i < primeiro.length; i++) {
            primeiro[i] = novoPrimeiro[i];
            segundo[i] = novoSegundo[i];
            terceiro[i] = novoTerceiro[i];
        }
    }

    public static void espelharHorizontal(int[] primeiro, int[] segundo, int[] terceiro, int largura, int altura) {

        int[] novoPrimeiro = new int[primeiro.length];
        int[] novoSegundo = new int[segundo.length];
        int[] novoTerceiro = new int[terceiro.length];

        for (int linha = 0; linha < altura; linha++) {
            for (int coluna = 0; coluna < largura; coluna++) {

                int antigo = linha * largura + coluna;//criação do indice.

                int novaColuna = largura - 1 - coluna; //inverte a coluna.

                int novo = linha * largura + novaColuna;//recria o indice.

                novoPrimeiro[novo] = primeiro[antigo];
                novoSegundo[novo] = segundo[antigo];
                novoTerceiro[novo] = terceiro[antigo];
            }
        }

        for (int i = 0; i < primeiro.length; i++) {
            primeiro[i] = novoPrimeiro[i];
            segundo[i] = novoSegundo[i];
            terceiro[i] = novoTerceiro[i];
        }
    }

    public static void espelharVertical(int[] primeiro, int[] segundo, int[] terceiro, int largura, int altura) {

        int[] novoPrimeiro = new int[primeiro.length];
        int[] novoSegundo = new int[segundo.length];
        int[] novoTerceiro = new int[terceiro.length];

        int acumulador = altura - 1;

        for (int linha = 0; linha < altura; linha++) {
            for (int coluna = 0; coluna < largura; coluna++) {

                int antigo = linha * largura + coluna;

                int novaLinha = acumulador;//troca as linhas superiores pelas inferiores.

                int novo = novaLinha * largura + coluna;

                novoPrimeiro[novo] = primeiro[antigo];
                novoSegundo[novo] = segundo[antigo];
                novoTerceiro[novo] = terceiro[antigo];
            }

            acumulador--;
        }

        for (int i = 0; i < primeiro.length; i++) {
            primeiro[i] = novoPrimeiro[i];
            segundo[i] = novoSegundo[i];
            terceiro[i] = novoTerceiro[i];
        }
    }

    public static void main(String[] args){
        int imagemSelecionada = lerInteiro("Digite a imagem a ser selecionada = 1 -> mapa, 2 -> dino, 3 -> bella e 4 -> Agnes");

        int acaoFeita = lerInteiro("Digite a ação a ser feita = 1 -> rotacao sentido horário 90, 2 -> espelhamento horizontal e 3 -> espelhamento vertical");

        lerArquivo(imagemSelecionada, acaoFeita);

    }
    
}
