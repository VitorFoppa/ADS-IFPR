public class Ex04 {
    
    public static void main(String[] args) {
        int multiplicacao = 0;
        //laço de repetição do primeiro numero
        for(int i = 1; i <=10; i++){
            //laço de repetição do segundo numero
            for(int j = 1; j <=10; j++){
                multiplicacao = i*j;
                System.out.println(i + " x " + j + " = " + multiplicacao);
            }
        }
    }
}
