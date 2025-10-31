public class Multiply123 {
    public static void main(String[] args) {
        int i = 0, sum = 0;
        for (i = 1 ; i <= 100; i++){         //1~10까지 반복
            sum += i;
            System.out.print(i);
            if (i <= 9){
                System.out.print("+");
            }
            else {
                System.out.print("=" + sum);
            }
        }
    }
}
