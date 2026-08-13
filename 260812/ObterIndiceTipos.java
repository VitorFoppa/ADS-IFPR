import java.util.Scanner;

public class ObterIndiceTipos {
    
    public static Scanner entrada = new Scanner(System.in);

    public static void mostrarVetor(int[] v){
        int i;
        for(i=0; i < v.length; i++){
            System.out.print(v[i] + " ");
        }

        System.out.println();
    }

//Numeros Real

    public static double lerReal(String mensagem){
        double valor;
        System.out.print(mensagem);
        valor = entrada.nextDouble();
        return valor;
    }

    public static int[] obterIndicesReal(double[] v, double numero){
        int i, z = 0, y = 0;
        
        for(i=0; i < v.length; i++){
            if(v[i] == numero){
                z++;
            }
        }

        int[] novoVetor = new int[z];

        for(i=0; i < v.length; i++){
            if(v[i] == numero){
                novoVetor[y] = i;
                y++;
            }
        }

        return novoVetor;
    }

    public static double[] obterNumerosReal() {
        return new double[]{5.1, 8.3, 4.3, 3.3, 2.4, 8.4, 2.3, 9.5, 3.3, 4.0, 9.5, 0.6};
    }


//LOGICOS

    public static boolean lerLogico(String mensagem){
        boolean valor;
        System.out.print(mensagem);
        valor = entrada.nextBoolean();
        return valor;
    }

    public static int[] obterIndicesLogico(boolean[] v, boolean numero){
        int i, z = 0, y = 0;
        
        for(i=0; i < v.length; i++){
            if(v[i] == numero){
                z++;
            }
        }

        int[] novoVetor = new int[z];

        for(i=0; i < v.length; i++){
            if(v[i] == numero){
                novoVetor[y] = i;
                y++;
            }
        }

        return novoVetor;
    }

    public static boolean[] obterNumerosLogico() {
        return new boolean[]{true, true, true, false, false, true, false, false};
    } 

//CARACTERE

    public static char lerCaractere(String mensagem){
        char valor;
        System.out.print(mensagem);
        valor = entrada.next().charAt(0);
        return valor;
    }

    public static int[] obterIndicesCaractere(char[] v, char numero){
        int i, z = 0, y = 0;
        
        for(i=0; i < v.length; i++){
            if(v[i] == numero){
                z++;
            }
        }

        int[] novoVetor = new int[z];

        for(i=0; i < v.length; i++){
            if(v[i] == numero){
                novoVetor[y] = i;
                y++;
            }
        }

        return novoVetor;
    }

    public static char[] obterNumerosCaractere() {
        return new char[]{'a', 'b', 'c', 'd', 'e', 'e', 'c', 'e'};
    } 


//STRING


    public static String lerString(String mensagem){
        String valor;
        System.out.print(mensagem);
        valor = entrada.next();
        return valor;
    }

    public static int[] obterIndicesString(String[] v, String numero){
        int i, z = 0, y = 0;
        
        for(i=0; i < v.length; i++){
            if(v[i].equals(numero)){
                z++;
            }
        }

        int[] novoVetor = new int[z];

        for(i=0; i < v.length; i++){
            if(v[i].equals(numero)){
                novoVetor[y] = i;
                y++;
            }
        }

        return novoVetor;
    }

    public static String[] obterNumerosString() {
        return new String[]{"uva", "banana", "uva", "maca", "banana", "pera", "uva", "goiaba"};
    } 



    public static void main(String[] args){
        double[] numeros = obterNumerosReal();
        double valor_buscar = lerReal("Digite o numero: ");
        mostrarVetor(obterIndicesReal(numeros, valor_buscar));

        boolean[] numeros2 = obterNumerosLogico();
        boolean valor_buscar2 = lerLogico("Digite a expressão: ");
        mostrarVetor(obterIndicesLogico(numeros2, valor_buscar2));

        char[] numeros3 = obterNumerosCaractere();
        char valor_buscar3 = lerCaractere("Digite a expressão: ");
        mostrarVetor(obterIndicesCaractere(numeros3, valor_buscar3));

        String[] numeros4 = obterNumerosString();
        String valor_buscar4 = lerString("Digite a expressão: ");
        mostrarVetor(obterIndicesString(numeros4, valor_buscar4));

    }
    
}
