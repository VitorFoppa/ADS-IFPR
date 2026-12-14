public class Strings {
        public static void main(String[] args) {
        String s1 = "Ola";
        String s2 = "Mundo";
        String frase = "  Programacao em Java  ";

        System.out.println("--- Declaracao e tamanho ---");
        System.out.println("s1 = " + s1);
        System.out.println("s2 = " + s2);
        System.out.println("tamanho de s2 = " + s2.length());

        System.out.println("\n--- Concatenacao ---");
        System.out.println("s1 + s2 = " + (s1 + s2));
        System.out.println("s1 + espaco + s2 = " + (s1 + " " + s2));
        System.out.println("s1 repetido 3x = " + s1.repeat(3));
        System.out.println("s1 + numero = " + s1 + " " + String.valueOf(2026));

        System.out.println("\n--- Acesso a caracteres ---");
        System.out.println("primeiro caractere de s2 = " + s2.charAt(0));
        System.out.println("ultimo caractere de s2 = " + s2.charAt(s2.length() - 1));
        System.out.println("trecho de s2 (1 a 3) = " + s2.substring(1, 4));

        System.out.println("\n--- Comparacao ---");
        String a = "Ola";
        String b = "Ola";
        String c = "ola";
        System.out.println("a = " + a + ", b = " + b + ", c = " + c);
        System.out.println("a igual a b = " + a.equals(b));
        System.out.println("a igual a c = " + a.equals(c));
        System.out.println("a igual a c (ignorando maiusculas) = " + a.equalsIgnoreCase(c));
        System.out.println("a menor que c = " + (a.compareTo(c) < 0));
        System.out.println("Ana menor que Bia = " + ("Ana".compareTo("Bia") < 0));

        System.out.println("\n--- Principais operacoes ---");
        String limpa = frase.trim();
        System.out.println("sem espacos nas pontas = [" + limpa + "]");
        System.out.println("maiusculas = " + limpa.toUpperCase());
        System.out.println("minusculas = " + limpa.toLowerCase());
        System.out.println("posicao de Java = " + limpa.indexOf("Java"));
        System.out.println("posicao de Python = " + limpa.indexOf("Python"));
        System.out.println("contem em = " + limpa.contains("em"));
        System.out.println("comeca com Prog = " + limpa.startsWith("Prog"));
        System.out.println("termina com Java = " + limpa.endsWith("Java"));
        System.out.println("trocando Java por Python = " + limpa.replace("Java", "Python"));

        System.out.println("\n--- Dividir e juntar ---");
        String[] partes = limpa.split(" ");
        System.out.println("quantidade de partes = " + partes.length);
        for (String p : partes) {
            System.out.println("parte: " + p);
        }
        System.out.println("juntando = " + String.join(", ", partes));

        System.out.println("\n--- Inverter e percorrer ---");
        System.out.println("s1 invertida = " + new StringBuilder(s1).reverse().toString());
        for (char ch : s2.toCharArray()) {
            System.out.print(ch + " ");
        }
        System.out.println();

        System.out.println("\n--- Imutabilidade ---");
        System.out.println("s1.upper() = " + s1.toUpperCase());
        System.out.println("s1 continua = " + s1);
    }
}
