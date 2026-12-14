public class Fibonatti {
    
    public static void main(String[] args) {
        
        int n = 25;
        int z = 1;
        int x = 1;
        int y = 0;

        for (int i = 1; i <= n; i++) {
            if(i == 1 || i ==2){
                System.out.println(z);
            }else{
                y = z+x;
                System.out.println(y);
                z = x;
                x = y;
            }
        }
    }
}
