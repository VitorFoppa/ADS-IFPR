public class TrocarCaracteres {

    public static String trocarCaracteres(String s, char a, char b){
        String novaString = "";

        for(int i=0; i<s.length(); i++){
            if(s.charAt(i) == a){
                novaString = novaString + b;
            }else{
                novaString = novaString + s.charAt(i);
            }
        }

        return novaString;

    }

    public static void main(String[] args){

        String palavra = "Banana";
        char a = 'a';
        char b = 'z';

        System.out.println(trocarCaracteres(palavra, a, b));

    }
    
}
