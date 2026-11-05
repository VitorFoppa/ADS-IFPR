public class VariaveisConstantes {
    public static void main(String[] args) {
        String nome = "Vitor";
        int idade = 26;
        double altura = 1.75;
        boolean estudante = true;

        System.out.println(nome);
        System.out.println(idade);
        System.out.println(altura);
        System.out.println(estudante);


        //Constantes

        final double PI = 3.14159;
        final double TAXA_JUROS = 0.05;

        double raio = 5;
        double area = PI * raio * raio;

        System.out.println("Valor de PI: " + PI);
        System.out.println("Taxa de juros: " + TAXA_JUROS);
        System.out.println("Área do círculo: " + area);
    }
}
