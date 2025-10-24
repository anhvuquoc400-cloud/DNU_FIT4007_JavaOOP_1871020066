import java.util.Scanner;

public class bai44 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap N: ");
        int N = sc.nextInt();
        boolean isPrime = true;

        if (N < 2) isPrime = false;
        else {
            for (int i = 2; i <= Math.sqrt(N); i++) {
                if (N % i == 0) {
                    isPrime = false;
                    break;
                }
            }
        }

        System.out.println(N + (isPrime ? " la " : " khong la ") + "so nguyen to");
    }
}
