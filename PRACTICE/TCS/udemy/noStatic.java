package PRACTICE.TCS.udemy;

public class noStatic {
    public static void main(String[] args) {
        System.out.println("Inside main method");
        new noStatic();

        // type casting (implicit, lower to higher)
        System.out.println();
        byte b = 100;
        int i = b;
        System.out.println(i);

        char ch = 'A';
        int x = ch;
        System.out.println(x);

        // higher to lower, explicit, here we need to explicitly define

        int a = 100;
        byte c = (byte) a;
        System.out.println(c);

        // 
        System.out.println(33+"44");
    }

    // non static variable
    int num;

    noStatic() {
        System.out.println("Inside the constructor");
    }

    // non static block
    {
        System.out.println("Inside non static block");
    }
    // static
    static {
        System.out.println("Inside static block");
    }
}
