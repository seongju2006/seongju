//import java.util.Scanner;

public class Foo {
    public static void main(String[] args) {
        int a=3, b=3, c=3;
        a += b;
        // a = 6 / b =3
        System.out.println(b + "/" + a);
        b = a++;
        // b = 6 / a = 7
        System.out.println(b + "/" + a);
        a = ++b;
        // a = 7 / b = 7
        System.out.println(a + "/" + b);
        a = c--;
        //a = 3 / c = 2
        System.out.println(a + "/" + c);
        b = --c;
        // b = 1 / c = 1
        System.out.println(b + "/" + c);
    }
}