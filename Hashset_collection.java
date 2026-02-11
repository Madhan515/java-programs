import java.util.HashSet;

public class Hashset_collection {
    public static void main(String[] args) {
        HashSet<Integer> hash = new HashSet<>();

        hash.add(10);
        hash.add(20);
        hash.add(30);
        hash.add(40);

        System.out.println(hash);

        hash.remove(20);

        System.out.println(hash);

    }
}
