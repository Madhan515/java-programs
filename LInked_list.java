import java.util.LinkedList;

public class LInked_list {
    public static void main(String[] args) {
        LinkedList<Integer> lnk = new LinkedList<>();

        lnk.add(23);
        lnk.add(45);
        lnk.add(57);
        lnk.add(67);
        lnk.add(35);

        System.out.println(lnk);

        lnk.remove(2);

        System.out.println(lnk);
    }
}
