public class Resto{

    public static void main(String[] args) {

        double i;
        
        i = 500;

        while(i <= 2000){
            if(i % 11 == 5){
                System.out.println(i);
            }
            i = i + 1;
        }

    }
}