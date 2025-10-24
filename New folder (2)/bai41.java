import java.util.Scanner;

public class bai41 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap N: ");
        int N = sc.nextInt();
        boolean isPower = false;

        int i = 1;
        while (i <= N) {
            if (i == N) {
                isPower = true;
                break;
            }
            i *= 2;
        }

        System.out.println(N + (isPower ? " la " : " khong la ") + "luy thua cua 2");
    }
}
