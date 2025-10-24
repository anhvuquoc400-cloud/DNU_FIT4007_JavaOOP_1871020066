import java.util.Scanner;

public class bai31 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap a: ");
        int a = sc.nextInt();
        System.out.print("Nhap b: ");
        int b = sc.nextInt();
        System.out.print("Nhap phep tinh (+, -, *, /, %): ");
        char op = sc.next().charAt(0);

        switch (op) {
            case '+' -> System.out.println("KQ: " + (a + b));
            case '-' -> System.out.println("KQ: " + (a - b));
            case '*' -> System.out.println("KQ: " + (a * b));
            case '/' -> {
                if (b != 0) System.out.println("KQ: " + (a / b));
                else System.out.println("Lỗi chia cho 0");
            }
            case '%' -> {
                if (b != 0) System.out.println("KQ: " + (a % b));
                else System.out.println("Lỗi chia cho 0");
            }
            default -> System.out.println("Phép tính không hợp lệ");
        }
    }
}
