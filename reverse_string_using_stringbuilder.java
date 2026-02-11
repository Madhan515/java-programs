public class reverse_string_using_stringbuilder {
    public static void main(String[] args) {
        String s = "hello world";
        StringBuilder sb = new StringBuilder(s);
        System.out.println("Reversed String:"+sb.reverse());
    }
}
