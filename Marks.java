import java.util.Scanner;
public class Marks {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        byte mark = sc.nextByte();
        if (mark<35) {
            System.out.println("___FAil___");
        }
        else {
            System.out.println("___Pass___");
        }
    }
}
