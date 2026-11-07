import java.util.ArrayList;

public class Registros {

    static class Aluno {
        public String nome;
        public int idade;
        public double nota;

        public Aluno(String nome, int idade, double nota) {
            this.nome = nome;
            this.idade = idade;
            this.nota = nota;
        }
    }

    record Livro(String titulo, int paginas, double preco) {}

    public static void mostrar(Aluno a) {
        System.out.println("Nome: " + a.nome + " | Idade: " + a.idade + " | Nota: " + a.nota);
    }

    public static void aumentarNota(Aluno a) {
        a.nota = a.nota + 1.0;
    }

    public static void main(String[] args) {
        System.out.println("--- Registro (classe comum) ---");
        Aluno a1 = new Aluno("Ana", 20, 8.5);
        System.out.println("nome = " + a1.nome);
        System.out.println("idade = " + a1.idade);
        System.out.println("nota = " + a1.nota);

        System.out.println("\n--- Alterando um campo ---");
        a1.nota = 9.0;
        System.out.println("nota apos alterar = " + a1.nota);

        System.out.println("\n--- Registro dentro de funcao ---");
        mostrar(a1);
        aumentarNota(a1);
        mostrar(a1);

        System.out.println("\n--- Dois registros independentes ---");
        Aluno a2 = new Aluno("Bruno", 22, 6.0);
        mostrar(a1);
        mostrar(a2);

        System.out.println("\n--- Referencia (mesmo objeto) ---");
        Aluno a3 = a1;
        a3.nome = "Carla";
        System.out.println("a1.nome = " + a1.nome);
        System.out.println("a3.nome = " + a3.nome);

        System.out.println("\n--- Registro moderno (dataclass) ---");
        Livro l1 = new Livro("Python Basico", 300, 59.9);
        Livro l2 = new Livro("Python Basico", 300, 59.9);
        System.out.println("l1 = Livro(titulo='" + l1.titulo() + "', paginas=" + l1.paginas() + ", preco=" + l1.preco() + ")");
        System.out.println("titulo = " + l1.titulo());
        System.out.println("l1 igual a l2 = " + l1.equals(l2));

        System.out.println("\n--- Vetor de registros ---");
        ArrayList<Aluno> turma = new ArrayList<>();
        turma.add(new Aluno("Ana", 20, 8.5));
        turma.add(new Aluno("Bruno", 22, 6.0));
        turma.add(new Aluno("Carla", 21, 9.5));
        double soma = 0;
        for (Aluno a : turma) {
            System.out.println(a.nome + " tem nota " + a.nota);
            soma += a.nota;
        }
        System.out.println("media da turma = " + (soma / turma.size()));
    }
}