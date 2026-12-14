public class VetoresIguais {

    public static int[] mascara(){
        int[] v = {1, 0, 1, 0, 1, 0, 0, 0, 0, 10};
        return v;
    }

    public static int[] igual(){
        int[] v = {1, 0, 1, 0, 1, 0, 0, 0, 0, 10};
        return v;
    }

    public static int[] diferente(){
        int[] v = {1, 0, 1, 0, 1, 0, 0, 0, 10};
        return v;
    }

    public static boolean valoresIguais(int[] v, int[] z){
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
        System.out.println(valoresIguais(mascara(), igual()));
        System.out.println(valoresIguais(mascara(), diferente()));
    }
    
}
