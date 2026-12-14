public class Vogais {

    public static int contarVogais(String s){
        int quantidade_vogais = 0;

        String s_minusculas = s.toLowerCase();

        for(int i=0; i < s_minusculas.length(); i++){
            if(s_minusculas.charAt(i) == 'a' || 
               s_minusculas.charAt(i) == 'e' || 
               s_minusculas.charAt(i) == 'i' || 
               s_minusculas.charAt(i) == 'o' || 
               s_minusculas.charAt(i) == 'u'){
                quantidade_vogais++;
            }
        }

        return quantidade_vogais;
    }

    public static void main(String[] args){

        String palavra = "alGOritmo";

        System.out.println(contarVogais(palavra));
    }
    
}
