public class OperacoesCadeia {

    public static int comprimento(String s){
        int valor = 0;

        valor = s.length();

        return valor;
    }

    public static void main(String[] args) {
        String s = "Algoritmo";

        System.out.println("O comprimento de " + s +" é " + comprimento(s));
        System.out.println(s.charAt(0));
        System.out.println(s.charAt(8));
        System.out.println(s.substring(4, 7));
        System.out.println(s.toUpperCase());
        System.out.println(s.toLowerCase());
        System.out.println(s + " e Estruturas");
    }
    
}
