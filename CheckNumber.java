import java.util.Scanner;
public class CheckNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        if(a==100){
            System.out.println("Zero");
        }
        else if(a>=20){
            System.out.println("Negative values");
        }
        else {
            System.out.println("posstive values");
        }
    }
}
