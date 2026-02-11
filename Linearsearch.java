import java.util.Scanner;
public class Linearsearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the size of array: ");
        byte size = sc.nextByte();
        byte[] arr = new byte[size];
        for (int i = 0; i <= size - 1; i++) {
            System.out.println("enetr valu for index arr[" + i + "] :");
            arr[i] = sc.nextByte();

        }
        System.out.println(" enter key element to be searched :");
        byte key = sc.nextByte();
        boolean found = false;
        int ind = 0;
        for (int i = 0; i <= size - 1; i++) {
            if (arr[i] == key) {
                found = true;
                ind = i;
            }
        }
        if (found == true) {
            System.out.println(key + " element found at index " + ind);
        } else {
            System.out.println(key + " element not found at any index");
        }
    }
}