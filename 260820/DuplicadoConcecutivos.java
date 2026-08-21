public class DuplicadoConcecutivos {

    public static String removerDuplicados(String s){
        String novaString = "";

        for(int i = 0; i<s.length(); i++){
            if(i > 0){
                if(s.charAt(i) == s.charAt(i-1)){

                }else{
                    novaString = novaString + s.charAt(i);
                }
            }else{
                novaString = novaString + s.charAt(i);
            }
        }

        return novaString;
    } 

    public static void main(String[] args){

        String teste = "abbccc";
        String teste2 = "banana";

        System.out.println(removerDuplicados(teste));
        System.out.println(removerDuplicados(teste2));

    }
    
}
