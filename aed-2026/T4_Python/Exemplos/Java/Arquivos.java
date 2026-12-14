import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Scanner;

public class Arquivos {
    public static void main(String[] args) throws IOException {
        String nome = "dados.txt";

        System.out.println("--- Escrita (modo w) ---");
        try (PrintWriter pw = new PrintWriter(new FileWriter(nome))) {
            pw.println("Ana;20;8.5");
            pw.println("Bruno;22;6.0");
        }
        System.out.println("arquivo criado");

        System.out.println("\n--- Acrescentar (modo a) ---");
        try (PrintWriter pw = new PrintWriter(new FileWriter(nome, true))) {
            pw.println("Carla;21;9.5");
        }
        System.out.println("linha acrescentada");

        System.out.println("\n--- Leitura completa (read) ---");
        String conteudo = Files.readString(Path.of(nome));
        System.out.print(conteudo);

        System.out.println("\n--- Leitura linha por linha ---");
        try (Scanner sc = new Scanner(new File(nome))) {
            while (sc.hasNextLine()) {
                String linha = sc.nextLine();
                System.out.println("linha: " + linha.trim());
            }
        }

        System.out.println("\n--- Leitura em lista (readlines) ---");
        List<String> linhas = Files.readAllLines(Path.of(nome));
        System.out.println("quantidade de linhas = " + linhas.size());

        System.out.println("\n--- Processando os dados ---");
        double soma = 0.0;
        for (String linha : linhas) {
            String[] partes = linha.trim().split(";");
            System.out.println(partes[0] + " tem nota " + partes[2]);
            soma += Double.parseDouble(partes[2]);
        }
        System.out.println("media = " + (soma / linhas.size()));

        System.out.println("\n--- Arquivo existe ---");
        File arquivo = new File(nome);
        System.out.println("existe = " + arquivo.exists());

        System.out.println("\n--- Arquivo inexistente ---");
        try (Scanner sc = new Scanner(new File("naoexiste.txt"))) {
            System.out.println(sc.nextLine());
        } catch (FileNotFoundException e) {
            System.out.println("erro: arquivo nao encontrado");
        }

        System.out.println("\n--- Apagando ---");
        arquivo.delete();
        System.out.println("existe apos apagar = " + arquivo.exists());
    }
}