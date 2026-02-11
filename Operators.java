public class Operators {
    public static void main(String[] args) {
        int [] arr = {2,3,4,5,6,9,8};
        int key = 7;
        boolean found = false;
        for (int num : arr) {
            if (num == key) {
                found = true;
                break;
            }
        }
        if (found == true) {
            System.out.println("true");
        }
        else {
            System.out.println("false");
        }
    }
}
