import java.util.Scanner;

class Rectangle {
    int width;
    int height;

    public int getArea() {
        return width * height;
    }
    public double get3Area() {
        return width * height * 0.5;
    }
}

public class RectApp {
    public static void main(String[] args) {
        Rectangle rect = new Rectangle();       // 객체 생성
        Scanner scanner = new Scanner(System.in);
        System.out.print("사각형의 밑변은 >> ");
        rect.width = scanner.nextInt();
        System.out.print("사각형의 윗변은 >> ");
        rect.height = scanner.nextInt();
        System.out.println("사각형의 면적은 " + rect.getArea());
        // scanner.close();

        Rectangle triangle = new Rectangle();
        System.out.print("삼각형의 밑변은 >> ");
        triangle.width = scanner.nextInt();
        System.out.print("삼각형의 밑변은 >> ");
        triangle.height = scanner.nextInt();
        System.out.println("삼각형의 면적은 " + triangle.get3Area());
        scanner.close();
    }
}
