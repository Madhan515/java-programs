import java.util.Scanner;
public class Averagemarks {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the 5 subject marks:");
        byte s1 = sc.nextByte();
        byte s2 = sc.nextByte();
        byte s3 = sc.nextByte();
        byte s4 = sc.nextByte();
        byte s5 = sc.nextByte();
        float sum = s1+s2+s3+s4+s5;
        if (sum/5<35) {
            System.out.println("you need an extra class");
        }
        else {
            System.out.println("you don't need an extra class");
        }
    }
}
