import java.util.Scanner;

public class Smallestnumber_arrays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size in arrays:");
        byte size = sc.nextByte();
        byte [] arr = new byte[size];
        System.out.println("Enter a arrays:");
        for (int i=0;i<=size-1;i++) {
            arr[i] = sc.nextByte();
        }
        byte temp = arr[0];
        for (int i=0;i<=size-1;i++) {
            if (temp<arr[i]) {
                arr[i]=temp;
            }
        }
        System.out.println("Enter the lowest number in arrays:"+temp);
    }
}
