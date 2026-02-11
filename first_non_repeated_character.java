public class first_non_repeated_character {
    public static void main(String[] args) {
        String str = "madhan";//mpdify it to accept user input
        for (int i =0;i<str.length();i++) {
            char ch = str.charAt(i);
            if (str.indexOf(ch) == str.lastIndexOf(ch)){
                System.out.println("First non-repeated characters:" + ch);
                break;
            }
        }
    }
}
