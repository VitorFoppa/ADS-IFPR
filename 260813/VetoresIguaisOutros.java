public class VetoresIguaisOutros {

    //Real

    public static double[] mascaraDouble(){
        double[] v = {1.3, 0.3, 1.4, 0.5, 1.2, 0.5, 0.3, 0.5, 0.6, 10};
        return v;
    }

    public static double[] igualDouble(){
        double[] v = {1.3, 0.3, 1.4, 0.5, 1.2, 0.5, 0.3, 0.5, 0.6, 10};
        return v;
    }

    public static double[] diferenteDouble(){
        double[] v = {1, 0, 1, 0, 1, 0, 0, 0, 10};
        return v;
    }

    public static boolean valoresIguaisDouble(double[] v, double[] z){
        if(v.length == z.length){
            for(int i=0; i<v.length; i++){
                if(v[i] != z[i]){
                    return false;
                }
            }
            return true;
        }else{
            return false;
        }
    }

    //loogico

    public static boolean[] mascaraLogico(){
        boolean[] v = {true, true, false, false, false, true, false, true, true, true};
        return v;
    }

    public static boolean[] igualLogico(){
        boolean[] v = {true, true, false, false, false, true, false, true, true, true};
        return v;
    }

    public static boolean[] diferenteLogico(){
        boolean[] v = {true, true, false, false, false, true, false, true, true};
        return v;
    }

    public static boolean valoresIguaisLogico(boolean[] v, boolean[] z){
        if(v.length == z.length){
            for(int i=0; i<v.length; i++){
                if(v[i] != z[i]){
                    return false;
                }
            }
            return true;
        }else{
            return false;
        }
    }

    //char

    public static char[] mascaraCaractere(){
        char[] v = {'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'f'};
        return v;
    }

    public static char[] igualCaractere(){
        char[] v = {'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'f'};
        return v;
    }

    public static char[] diferenteCaractere(){
        char[] v = {'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'd'};
        return v;
    }

    public static boolean valoresIguaisCaractere(char[] v, char[] z){
        if(v.length == z.length){
            for(int i=0; i<v.length; i++){
                if(v[i] != z[i]){
                    return false;
                }
            }
            return true;
        }else{
            return false;
        }
    }

    //String

    public static String[] mascaraString(){
        String[] v = {"agua", "coca", "fanta", "guarana", "sukita"};
        return v;
    }

    public static String[] igualString(){
        String[] v = {"agua", "coca", "fanta", "guarana", "sukita"};
        return v;
    }

    public static String[] diferenteString(){
        String[] v = {"', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'd'"};
        return v;
    }

    public static boolean valoresIguaisString(String[] v, String[] z){
        if(v.length == z.length){
            for(int i=0; i<v.length; i++){
                if(v[i] != z[i]){
                    return false;
                }
            }
            return true;
        }else{
            return false;
        }
    }

    public static void main(String[] args){
        System.out.println(valoresIguaisDouble(mascaraDouble(), igualDouble()));
        System.out.println(valoresIguaisDouble(mascaraDouble(), diferenteDouble()));
        System.out.println(valoresIguaisLogico(mascaraLogico(), igualLogico()));
        System.out.println(valoresIguaisLogico(mascaraLogico(), diferenteLogico()));
        System.out.println(valoresIguaisCaractere(mascaraCaractere(), igualCaractere()));
        System.out.println(valoresIguaisCaractere(mascaraCaractere(), diferenteCaractere()));
        System.out.println(valoresIguaisString(mascaraString(), igualString()));
        System.out.println(valoresIguaisString(mascaraString(), diferenteString()));
    }
    
}
