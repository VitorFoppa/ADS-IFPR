import java.util.Scanner;

public class Separadores {

    public static Scanner entrada = new Scanner(System.in);

    public static char lerCaractere(String mensagem){
        char valor;
        System.out.print(mensagem);
        valor = entrada.next().charAt(0);
        return valor;
    }

    public static int lerInteiro(String mensagem){
        int valor;
        System.out.print(mensagem);
        valor = entrada.nextInt();
        return valor;
    }

    //REAL

    public static void mostrarVetorReal(double[] v, char separador){
        int i;
        for(i=0; i < v.length; i++){
            if(i == (v.length-1)){
                System.out.print(v[i]);
            }else{
                System.out.print(v[i] + "" + separador);
            }
        }

        System.out.println();
    }

    public static void mostrarVetorRealSeparador(double[] v, char separador, int numero){
        int i;
        int contador = 0;
        for(i=0; i < v.length; i++){
            if(i == (v.length-1)){
                System.out.print(v[i]);
            }else if(contador == (numero-1)){
                System.out.print(v[i]);
            }else{
                System.out.print(v[i] + "" + separador);
            }

            contador++;

            if(numero == (contador)){
                System.out.println();
                contador = 0;
            }
        }

        System.out.println();
    }

    public static double[] VetorReal (){
        double[] v = {1.3, 2.5, 3.1, 4.8, 5.4, 4.3, 3.9, 2.0, 1.9};
        return v;
    }

    //logico

    public static void mostrarVetorLogico(boolean[] v, char separador){
        int i;
        for(i=0; i < v.length; i++){
            if(i == (v.length-1)){
                System.out.print(v[i]);
            }else{
                System.out.print(v[i] + "" + separador);
            }
        }

        System.out.println();
    }

    public static void mostrarVetorLogicoSeparador(boolean[] v, char separador, int numero){
        int i;
        int contador = 0;
        for(i=0; i < v.length; i++){
            if(i == (v.length-1)){
                System.out.print(v[i]);
            }else if(contador == (numero-1)){
                System.out.print(v[i]);
            }else{
                System.out.print(v[i] + "" + separador);
            }

            contador++;

            if(numero == (contador)){
                System.out.println();
                contador = 0;
            }
        }

        System.out.println();
    }

    public static boolean[] VetorLogico (){
        boolean[] v = {true, true, true, false, false, true, false};
        return v;
    }

    //caractere

    public static void mostrarVetorCaractere(char[] v, char separador){
        int i;
        for(i=0; i < v.length; i++){
            if(i == (v.length-1)){
                System.out.print(v[i]);
            }else{
                System.out.print(v[i] + "" + separador);
            }
        }

        System.out.println();
    }

    public static void mostrarVetorCaractereSeparador(char[] v, char separador, int numero){
        int i;
        int contador = 0;
        for(i=0; i < v.length; i++){
            if(i == (v.length-1)){
                System.out.print(v[i]);
            }else if(contador == (numero-1)){
                System.out.print(v[i]);
            }else{
                System.out.print(v[i] + "" + separador);
            }

            contador++;

            if(numero == (contador)){
                System.out.println();
                contador = 0;
            }
        }

        System.out.println();
    }

    public static char[] VetorCaractere (){
        char[] v = {'a', 'b', 'c', 'd', 'e'};
        return v;
    }

    //String

    public static void mostrarVetorString(String[] v, char separador){
        int i;
        for(i=0; i < v.length; i++){
            if(i == (v.length-1)){
                System.out.print(v[i]);
            }else{
                System.out.print(v[i] + "" + separador);
            }
        }

        System.out.println();
    }

    public static void mostrarVetorStringSeparador(String[] v, char separador, int numero){
        int i;
        int contador = 0;
        for(i=0; i < v.length; i++){
            if(i == (v.length-1)){
                System.out.print(v[i]);
            }else if(contador == (numero-1)){
                System.out.print(v[i]);
            }else{
                System.out.print(v[i] + "" + separador);
            }

            contador++;

            if(numero == (contador)){
                System.out.println();
                contador = 0;
            }
        }

        System.out.println();
    }

    public static String[] VetorString (){
        String[] v = {"abacate", "manga", "uva", "pera", "maca"};
        return v;
    }

    public static void main(String[] args){
        mostrarVetorReal(VetorReal(), lerCaractere("Digite o caractere separador: "));
        mostrarVetorLogico(VetorLogico(), lerCaractere("Digite o caractere separador: "));
        mostrarVetorCaractere(VetorCaractere(), lerCaractere("Digite o caractere separador: "));
        mostrarVetorString(VetorString(), lerCaractere("Digite o caractere separador: "));

        mostrarVetorRealSeparador(VetorReal(), lerCaractere("Digite o caractere separador: "), lerInteiro("Digite um numero: "));
        mostrarVetorLogicoSeparador(VetorLogico(), lerCaractere("Digite o caractere separador: "), lerInteiro("Digite um numero: "));
        mostrarVetorCaractereSeparador(VetorCaractere(), lerCaractere("Digite o caractere separador: "), lerInteiro("Digite um numero: "));
        mostrarVetorStringSeparador(VetorString(), lerCaractere("Digite o caractere separador: "), lerInteiro("Digite um numero: "));
    }
    
}
