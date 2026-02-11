import java.util.HashMap;

public class hashmap_collection {
    public static void main(String[] args) {
        HashMap<Integer,Character> map = new HashMap<>();

        map.put(2,'a');
        map.put(3,'m');
        map.put(4,'e');

        System.out.println(map);

        map.remove(2);

        System.out.println(map);
    }
}
