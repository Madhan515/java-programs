import java.util.Locale;

public class pangram_check {
    public static void main(String[] args) {
        //modify it to accept user input
        String str = "The quick brown fox jumps over the lazy dog";
        str = str.toLowerCase();
        boolean pangram = true;

        for (char ch = 'a'; ch <= 'z'; ch++) {
            if (str.indexOf(ch) == -1) {
                pangram = false;
                break;
            }
        }
        System.out.println("Pangram?"+pangram);
    }
}
