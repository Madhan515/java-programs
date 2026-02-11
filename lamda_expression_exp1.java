public class lamda_expression_exp1 {
    interface a {
        void display();
    }

    interface b {
        void dis ();
    }

    public static void main(String[] args) {
        a a1 = ()-> {
            System.out.println("hi hari!");
        };

        b b1 = ()-> {
            System.out.println("hi upesh!");
        };

        a1.display();
        b1.dis();
    }
}
