import java.util.Scanner;

public class bai40 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N;

        do {
            System.out.print("Nhap N > 0: ");
            N = sc.nextInt();
        } while (N <= 0);

        System.out.println("Ban da nhap dung: " + N);
    }
}
