class std {
    void data(String name) {
        name = name;
        System.out.println(name);
    }

    void demo(int age)  {
        age = age;
        System.out.println(age);
    }
}
public class test1 {
    public static void main(String[] args) {
        std s = new std();

        s.data("madhu");

        s.demo(18);
    }
}
