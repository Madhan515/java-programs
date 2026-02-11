import java.util.Scanner;

public class Array_square {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the size of array: ");
        byte size = sc.nextByte();
        byte[] arr = new byte[size];
        for (int i = 0; i <= size - 1; i++) {
            System.out.println("enetr valu for index arr[" + i + "] :");
            arr[i] = sc.nextByte();

        }
        for (int ele:arr){
            System.out.println(ele+" square is "+(ele * ele));
        }
    }
}