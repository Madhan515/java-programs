import java.util.Scanner;

public class Large_smallnumber_arrays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size in arrays:");
        byte size = sc.nextByte();
        byte [] arr = new byte[size];
        System.out.println("Enter an arrays:");
        for (int i=0;i<=size-1;i++) {
                arr[i] = sc.nextByte();
        }
        int Large = arr[0];
        int Small = arr[0];
        for (int i=0;i<=size-1;i++) {
            if (Large < arr[i]) {
                Large = arr[i];
            }
            if (Small > arr[i]) {
                Small = arr[i];
            }
        }
        System.out.println("Enter Largest number in arrays:" + Large);
        System.out.println("Enter Smallest number in arrays:" + Small);
    }
}
