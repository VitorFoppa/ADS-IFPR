public class SequenciaIJ2 {

    public static void main(String[] args) {

        int i = 1;
        int j = 7;
        while(i<=9){
            while(j>4){
                System.out.println("I=" + i + " J=" + j);
                j--;
            }
            j=7;
            i = i + 2;
        }
    }
    
}
