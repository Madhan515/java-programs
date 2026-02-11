import java.util.Scanner;

public class Even_Oddnumbers_arrays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Size arrays:");
        byte size = sc.nextByte();
        byte [] arr = new byte[size];
        System.out.println("Enter an arrys:");
        for (int i=0;i<=size-1;i++) {
            arr [i] = sc.nextByte();
        }
        int Even = 0;
        int Odd = 0;
        for (int i=0;i<=size-1;i++) {
            if (arr[i]%2==0) {
                Even++;
            }
            if (arr[i]%2!=0) {
                Odd++;
            }
        }
        System.out.println("Enter Even total number:"+Even);
        System.out.println("Enter Odd total number:"+Odd);
    }
}
