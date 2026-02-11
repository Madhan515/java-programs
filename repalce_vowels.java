public class repalce_vowels {
    public static void main(String[] args) {
        String str = "beautiful";//modify it to accept user input
        String replaced = str.replaceAll("[aeiouAEIOU]","*");
        System.out.println("Before replacement:"+str);
        System.out.println("After replacement:" + replaced);
    }
}
