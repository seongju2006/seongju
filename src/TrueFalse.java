// import java.util.Scanner;

public class TrueFalse {
    public static void main(String[] args) {
        int a = 33, b = 13;
        int big = (a > b) ? a : b;
        System.out.println("삼항 연산자 : big = " + big);

        if (a > b) {
            System.out.println("if문 : big = " + a);
        }
        else{
            System.out.println("if문 : big = " + b);
        }
    }
} 