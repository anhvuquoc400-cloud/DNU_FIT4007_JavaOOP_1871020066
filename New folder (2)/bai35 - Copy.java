import java.util.Scanner;

public class bai35 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap N: ");
        int N = sc.nextInt();
        long gt = 1;

        for (int i = 1; i <= N; i++) {
            gt *= i;
        }

        System.out.println(N + "! = " + gt);
    }
}
