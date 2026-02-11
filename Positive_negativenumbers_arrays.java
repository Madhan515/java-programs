import java.util.Scanner;

public class Positive_negativenumbers_arrays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size an arrays:");
        byte size = sc.nextByte();
        byte [] arr = new byte[size];
        System.out.println("Enter an arrays:");
        for (int i=0;i<=size-1;i++) {
            arr[i] = sc.nextByte();
        }
        int positive = 0;
        int negative = 0;
        for (int i=0;i<=size-1;i++) {
            if (arr[i]>0) {
                positive++;
            }
            if (arr[i]<0) {
                negative++;
            }
        }
        System.out.println("Enter total positive number:"+positive);
        System.out.println("Enter total negative number:"+negative);
    }
}
