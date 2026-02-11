public class Count {
    public static void main(String[] args) {
        int count_add = 0;
        for (int i=1;i<=10;i++) {
            if (i%2!=0) {
                count_add++;
                System.out.println(i);
            }
        }
        System.out.println("Count:"+count_add);
    }
}
