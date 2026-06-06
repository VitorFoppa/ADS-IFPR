public class SequenciaIJ3 {
    
    public static void main(String[] args) {

        int i = 1;
        int j = 7;
        int z = j - 2;
        while(i<=9){
            while(j>=z){
                System.out.println("I=" + i + " J=" + j);
                j--;
            }
            j = j + 5;
            i = i + 2;
            z = z + 2;
        }
    }
}
