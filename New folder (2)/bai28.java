import java.util.Scanner;
public class bai28 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap so N (0-9): ");
        int n = sc.nextInt();

        switch (n) {
            case 0 -> System.out.println("Không");
            case 1 -> System.out.println("Một");
            case 2 -> System.out.println("Hai");
            case 3 -> System.out.println("Ba");
            case 4 -> System.out.println("Bốn");
            case 5 -> System.out.println("Năm");
            case 6 -> System.out.println("Sáu");
            case 7 -> System.out.println("Bảy");
            case 8 -> System.out.println("Tám");
            case 9 -> System.out.println("Chín");
            default -> System.out.println("Vui lòng nhập số từ 0 đến 9");
        }
    }
}
