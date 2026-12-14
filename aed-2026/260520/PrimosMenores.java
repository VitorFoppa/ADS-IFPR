public class PrimosMenores {
    
    public static void main(String[] args) {
        
        int n = 100000;
        boolean primo;
        int i, j;
        int contador = 0;

        for(i=2; i<=n; i++){ 
            primo = true;
            for(j=2; j<i; j++){
                if(i%j == 0){
                    primo = false;
                    break;
            }
        }
            if(primo){
                contador++;
                System.out.println(i);
            }
        
        }
        System.out.println(contador);
    }
}
