public class Modularizacao {
    
    public static void decrescente(int x){
        if(x > 0){
            System.out.println(x);
            decrescente(x-1);
        }
    }

    public static int somatoria(int x){
        if(x>0){
            return x + somatoria(x-1);
        }
        return 0;
    }

    public static int fatorial(int x){
        if(x>0){
            return x * fatorial(x-1);
        }
        return 1;
    }

    public static void main(String[] args){
        int valor = 4;

        decrescente(valor);
        System.out.println(somatoria(valor));
        System.out.println(fatorial(valor));
    }
}
