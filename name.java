public class name {
    String name;
    int age;

    void data(String name) {
        name = name;
        System.out.println(name);
    }

    void cha(int age,String name){
        age = age;
        name = name;
        System.out.println(age);
        System.out.println(name);
    }

    public static void main(String[] args) {
        name sc = new name();

        sc.data("madhu");
        sc.cha(18,"madhan");


    }
}
