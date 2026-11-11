import java.util.HashMap;
import java.util.HashSet;

public class hash {

    public static void hashmap(){
        HashMap<String, Integer> mapa = new HashMap<>();
        mapa.put("cascavel", 372026);
        mapa.put("corbelia", 17470);
        int x = mapa.get("cascavel");
        int y = mapa.get("corbelia");
        System.out.println(x);
        System.out.println(y);
        System.out.println(mapa.size());
    }

    public static void hashset(){
        HashSet<String> set = new HashSet<>();
        set.add("a");
        set.add("b");
        set.add("a");
        boolean b = set.contains("a");
        System.out.println(b);
        System.out.println(set.size());
    }

    public static void main(String[] args){
        hashmap();
        hashset();
    }
    
}
