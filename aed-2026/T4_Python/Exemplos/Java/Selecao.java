public class Selecao {
    public static void main(String[] args) {
        int idade = 20;
        double nota = 7.5;
        int dia = 3;

        System.out.println("--- if simples ---");
        if (idade >= 18) {
            System.out.println("Maior de idade");
        }

        System.out.println("\n--- if-else ---");
        if (nota >= 6) {
            System.out.println("Aprovado");
        } else {
            System.out.println("Reprovado");
        }

        System.out.println("\n--- Selecao encadeada ---");
        if (nota >= 9) {
            System.out.println("Conceito A");
        } else if (nota >= 7) {
            System.out.println("Conceito B");
        } else if (nota >= 5) {
            System.out.println("Conceito C");
        } else {
            System.out.println("Conceito D");
        }

        System.out.println("\n--- Selecao multipla ---");
        switch (dia) {
            case 1:
                System.out.println("Dia: Domingo");
                break;
            case 2:
                System.out.println("Dia: Segunda-feira");
                break;
            case 3:
                System.out.println("Dia: Terca-feira");
                break;
            case 4:
                System.out.println("Dia: Quarta-feira");
                break;
            case 5:
                System.out.println("Dia: Quinta-feira");
                break;
            case 6:
                System.out.println("Dia: Sexta-feira");
                break;
            case 7:
                System.out.println("Dia: Sabado");
                break;
            default:
                System.out.println("Dia invalido");
        }

        switch (dia) {
            case 1:
            case 7:
                System.out.println("Tipo: Fim de semana");
                break;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                System.out.println("Tipo: Dia util");
                break;
            default:
                System.out.println("Tipo: Invalido");
        }
    }
}