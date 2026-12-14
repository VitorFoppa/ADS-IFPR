import java.util.Arrays;

public class Matrizes {
    public static void main(String[] args) {
        int[][] m = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        int[][] zeros = new int[2][4];

        System.out.println("--- Declaracao e inicializacao ---");
        System.out.println("m = " + Arrays.deepToString(m));
        System.out.println("zeros = " + Arrays.deepToString(zeros));

        System.out.println("\n--- Tamanho ---");
        System.out.println("linhas de m = " + m.length);
        System.out.println("colunas de m = " + m[0].length);
        System.out.println("zeros: " + zeros.length + " linhas e " + zeros[0].length + " colunas");

        System.out.println("\n--- Acesso por indices ---");
        System.out.println("m[0][0] = " + m[0][0]);
        System.out.println("m[1][2] = " + m[1][2]);
        System.out.println("ultimo = " + m[m.length - 1][m[0].length - 1]);
        m[1][1] = 50;
        System.out.println("apos m[1][1] = 50: " + Arrays.deepToString(m));

        System.out.println("\n--- Percurso por linhas e colunas ---");
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                System.out.printf("%3d", m[i][j]);
            }
            System.out.println();
        }

        System.out.println("\n--- Percurso direto (for each) ---");
        int soma = 0;
        for (int[] linha : m) {
            for (int valor : linha) {
                soma += valor;
            }
        }
        System.out.println("soma de todos = " + soma);

        System.out.println("\n--- Soma por linha ---");
        for (int i = 0; i < m.length; i++) {
            int s = 0;
            for (int j = 0; j < m[i].length; j++) {
                s += m[i][j];
            }
            System.out.println("linha " + i + " = " + s);
        }

        System.out.println("\n--- Soma por coluna ---");
        for (int j = 0; j < m[0].length; j++) {
            int s = 0;
            for (int i = 0; i < m.length; i++) {
                s += m[i][j];
            }
            System.out.println("coluna " + j + " = " + s);
        }

        System.out.println("\n--- Diagonal principal ---");
        int diagonal = 0;
        for (int i = 0; i < m.length; i++) {
            diagonal += m[i][i];
        }
        System.out.println("soma da diagonal = " + diagonal);

        System.out.println("\n--- Transposta ---");
        int[][] t = new int[3][3];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                t[j][i] = m[i][j];
            }
        }
        System.out.println("t = " + Arrays.deepToString(t));

        System.out.println("\n--- Matriz irregular ---");
        int[][] irregular = {{1}, {2, 3}, {4, 5, 6}};
        for (int i = 0; i < irregular.length; i++) {
            System.out.println("linha " + i + " tem " + irregular[i].length + " elementos");
        }
        System.out.println("irregular = " + Arrays.deepToString(irregular));
    }
}