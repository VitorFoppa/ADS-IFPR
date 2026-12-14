public class Main2 {
    public static void main(String[] args){
        imprimirMensagem();
        imprimirExpressao();
    }

    //Comentario em java é com duas //

    public static void imprimirMensagem(){
        System.out.println("Hello world");
    }

    public static void imprimirExpressao(){
        int p = 2;
        int q = 3;
        int r = 12;
        //double s = 4.5;
        System.out.println((100 * q) / p + r);
        System.out.println(r % (p - 1) - q * r);
        System.out.println(p * r % 5 - q / 2);
    }
}
