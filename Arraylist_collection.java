import java.util.ArrayList;

public class Arraylist_collection {
    public static void main(String[] args) {
        ArrayList<String> arr = new ArrayList<>();

        arr.add("madhan");
        arr.add("Thulasi");
        arr.add("Yuva");
        arr.add("Chiru");

        System.out.println(arr);

        arr.remove(3);

        System.out.println(arr);
    }
}
