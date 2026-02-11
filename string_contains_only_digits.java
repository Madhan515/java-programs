public class string_contains_only_digits {
    public static void main(String[] args) {
        String str = "12345";//modify it to accept user input
        boolean isDigitOnly = str.matches("[0-9]+");
        System.out.println("only digits?" + isDigitOnly);
    }
}
