class bio {
    String name;
    int age;
    public void display (String name,int age) {
        name = name;
        age = age;
        System.out.println(name);
        System.out.println(age);
    }
}
public class Objectexample {
    public static void main(String[] args) {
        bio s1 = new bio();

        s1.display("madhan", 18);
    }
}
