import java.util.Arrays;

public class anagram_check {
    public static void main(String[] args) {
        String str1 = "listen";//modify it to accept user input
        String str2 = "silent";//modify it to accept user input
        char[] arr1 = str1.toCharArray();
        char[] arr2 = str2.toCharArray();
        Arrays.sort(arr1);
        Arrays.sort(arr2);
        if (Arrays.equals(arr1,arr2)) {
            System.out.println("Anagram");
        }
        else {
            System.out.println("Not Anagram");
        }
    }
}
