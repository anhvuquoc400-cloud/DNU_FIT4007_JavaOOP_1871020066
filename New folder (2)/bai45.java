import java.util.Scanner;

public class bai45 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap N: ");
        int N = sc.nextInt();
        int sum = 0;

        while (N > 0) {
            sum += N % 10;
            N /= 10;
        }

        System.out.println("Tong cac chu so = " + sum);
    }
}
