public class Inverter {

    public static String inverter(String v){
        String novaString = "";
        int contador = 0;

        for(int i = v.length() - 1; i >= 0; i--){
            novaString = novaString + v.charAt(i);
        }

        return novaString;
    }

    public static String removerEspacos(String s){
        String resultado = "";

        for (int i=0; i<s.length(); i++){
            if(s.charAt(i) != ' '){
                resultado = resultado + s.charAt(i);
            };
        }

        return resultado;
    }


    public static boolean testarPalindromo(String s){
        int contador = s.length() - 1;

        for (int i = 0; i < s.length() / 2; i++){
            if (s.charAt(i) != s.charAt(contador)){
                return false;
            }

            contador--;
        }

        return true;
    }

    public static void main(String[] args){
        
        String palavra = "subi no oonibus";

        System.out.println(inverter(palavra));
        System.out.println(removerEspacos(palavra));
        System.out.println(testarPalindromo((removerEspacos(palavra))));
    }
}
