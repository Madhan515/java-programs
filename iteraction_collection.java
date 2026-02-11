import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;

public class iteraction_collection {
    public static void main(String[] args) {
        ArrayList<String> arr = new ArrayList<>();

       arr.add("madhan");
        arr.add("Thulasi");
        arr.add("Yuva");
        arr.add("Chiru");

        System.out.println(arr);


        Iterator<String> it = arr.iterator();
        try {
            while (it.hasNext()) {
                System.out.println(it.next());
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
