public class Encapsulation_class {
    static class student {
        private String name;
        private int age;
        private String rollno;

        public String getName() {
            return name;
        }
        public void setName(String a) {
            name = a;
        }

        public int getAge() {
            return age;
        }

        public void setAge(int b) {
            age = b;
        }
        public String getRollno(){
            return rollno;
        }
        public void setRollno(String c) {
            rollno = c;
        }
    }

    public static void main(String[] args) {
        student s = new student();
        s.setName("Madhan");
        System.out.println(s.getName());
        s.setAge(18);
        System.out.println(s.getAge());
        s.setRollno("24HR1A05A7");
        System.out.println(s.getRollno());
    }
}
