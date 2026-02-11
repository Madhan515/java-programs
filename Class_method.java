class student {
    String name;
    int age;
    public void student (String name,int age) {
        name = name;
        age = age;
        System.out.println(name);
        System.out.println(age);
    }
}

public class Class_method {
    public static void main(String[] args) {
        student s1 = new student();

        s1.student("madhan",18);

    }
}
