import java.util.Scanner;

public class bai36 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap N: ");
        int N = sc.nextInt();

        for (int i = N; i >= 1; i--) {
            System.out.println(i);
        }
    }
}
