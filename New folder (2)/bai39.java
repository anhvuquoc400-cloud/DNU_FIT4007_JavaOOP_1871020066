import java.util.Scanner;

public class bai39 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap S: ");
        int S = sc.nextInt();
        int sum = 0;
        int i = 0;

        while (sum <= S) {
            i++;
            sum += i;
        }

        System.out.println("Nho nhat la: " + i);
    }
}
