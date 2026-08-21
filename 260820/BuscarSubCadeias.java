public class BuscarSubCadeias {

    public static int buscarSubcadeia(String s, String p){
        int numero = -1;
        int contador = 0;
        int idx = 0;

        for(int i=0; i<s.length(); i++){
            if(s.charAt(i) == p.charAt(0)){
                idx = i;
                for(int j=0; j<p.length(); j++){
                    if(s.charAt(i+j) == p.charAt(j)){
                        contador++;
                    }
                }
            }
        }

        if(contador == p.length()){
            numero = idx;
        }

        return numero;
    }

    public static void main(String[] args){
        String palavra = "algoritmo";
        String busca = "rit";

        System.out.println(buscarSubcadeia(palavra, busca));
    }
    
}
