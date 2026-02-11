import java.util.Scanner;

public class Reverse_words_runtime {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the words:");//Enter comma-separated words
        String input = sc.nextLine();
        sc.close();
        String[] words = input.split(",");//split input by comma
        StringBuilder sb = new StringBuilder();
        for (int i = 0;i<words.length;i++) {
            //Reverse each word
            String reversed = new StringBuilder(words[i]).reverse().toString();
            sb.append(reversed);
            if (i< words.length-1) {
                sb.append(",");
            }
        }
        //output
        System.out.println("OUTPUT:");
        System.out.println(sb.toString());
    }
}
