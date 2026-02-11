import java.util.Scanner;

public class LargeNumber_arrays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size in  Arrays:");
        byte size = sc.nextByte();
        byte [] arr = new byte[size];
        byte temp = arr[0];
        System.out.println("Enter an arrays:");
        for (int i=0;i<=size-1;i++) {
            arr[i] = sc.nextByte();
        }
        for (int i=0;i<=size-1;i++) {
            if (temp<arr[i]) {
                temp = arr[i];
            }
        }
        System.out.println("Enter Highest number in array:"+temp);
    }
}
