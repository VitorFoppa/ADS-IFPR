public class Vetoresss {

    public static boolean validadorSenha(String s){

        boolean senha1 = false;
        boolean senha2 = false;
        boolean senha3 = false;

        if(s.length() > 6 && s.length() < 12){
            senha1 = true;
        }

        for(int i=0; i < s.length(); i++){
            char c = s.charAt(i);
            if(Character.isUpperCase(c)){
                senha2 = true;
            }

        }

        for(int i=0; i < s.length(); i++){
            if(s.charAt(i) == '0'){
                senha3 = true;
            }
            if(s.charAt(i) == '1'){
                senha3 = true;
            }
            if(s.charAt(i) == '2'){
                senha3 = true;
            }
            if(s.charAt(i) == '3'){
                senha3 = true;
            }
            if(s.charAt(i) == '4'){
                senha3 = true;
            }
            if(s.charAt(i) == '5'){
                senha3 = true;
            }
            if(s.charAt(i) == '6'){
                senha3 = true;
            }
            if(s.charAt(i) == '7'){
                senha3 = true;
            }
            if(s.charAt(i) == '8'){
                senha3 = true;
            }
            if(s.charAt(i) == '9'){
                senha3 = true;
            }
        }

        return (senha1 && senha2 && senha3);
    }

    public static void main(String[] args) {
        String senha = "Abacate4";

        System.out.println(validadorSenha(senha));
    }
    
}
