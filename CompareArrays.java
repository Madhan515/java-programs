import java.util.Scanner;
public class CompareArrays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the size of array: ");
        byte size1 = sc.nextByte();
        byte[] arr1 = new byte[size1];
        for (int i = 0; i <= size1 - 1; i++) {
            System.out.println("enetr valu for index arr[" + i + "] :");
            arr1[i] = sc.nextByte();

        }
        System.out.println("enter the size of array: ");
        byte size2 = sc.nextByte();
        byte[] arr2 = new byte[size2];
        for (int i = 0; i <= size2 - 1; i++) {
            System.out.println("enetr valu for index arr[" + i + "] :");
            arr2[i] = sc.nextByte();
        }
        System.out.println("printing same elements ..........!");
        for (int ele1:arr1){
            for (int ele2:arr2){
                if(ele1==ele2){
                    System.out.println(ele1);
                }
            }
        }
    }
}