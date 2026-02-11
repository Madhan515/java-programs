import java.util.Scanner;

public class Oddnumber_arrays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a size Arrays:");
        byte size = sc.nextByte();
        byte [] arr = new byte[size];
        int count = 0;
        System.out.println("Enter an Arrays:");
        for (int i=0;i<=size-1;i++) {
            arr[i]= sc.nextByte();
        }
        for (int i=0;i<=size-1;i++) {
            if (arr[i]%2!=0) {
                count ++;
            }
        }
        System.out.println("Total odd number in arrays:"+count);
    }
}
