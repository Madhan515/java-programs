import java.util.Scanner;

public class count_frequency_character {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();//modify it to accept user input
        char target = sc.next().charAt(0);//modify it to accept user input
        int count = 0;
        for (char ch : str.toCharArray()) {
            if (ch == target) count++;
        }
        System.out.println("Frequency of '"+ target +"':" + count);
    }
}
