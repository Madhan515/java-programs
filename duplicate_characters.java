import java.util.HashMap;

public class duplicate_characters {
    public static void main(String[] args) {
        String str = "programming";//modify it to accept user input
        HashMap<Character,Integer> map = new HashMap<>();

        for (char ch : str.toCharArray()) {
            map.put(ch,map.getOrDefault(ch,0) + 1);
        }
        System.out.println("Duplicate character:");
        for (char ch : map.keySet()) {
            if (map.get(ch)>1) {
                System.out.println(ch + " -> " + map.get(ch));
            }
        }
    }
}
