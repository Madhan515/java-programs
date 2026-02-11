import java.util.Scanner;
public class Arrays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a array size :");
        byte size = sc.nextByte();
        int [] arr = new int[size];
        int i;
        for (i=0;i<=size;i++) {
            System.out.println("enter the element at index a["+i+"] :");
            arr[i] = sc.nextInt();
        }
        for (int j=0;j<=arr.length;j++) {
            System.out.println(arr[1]);
        }
    }
}
