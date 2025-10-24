import java.util.Scanner;

public class bai29 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap gioi tinh (0: Nam, 1: Nu, 2: Khac): ");
        int gt = sc.nextInt();

        switch (gt) {
            case 0 -> System.out.println("Nam");
            case 1 -> System.out.println("Nữ");
            case 2 -> System.out.println("Khác");
            default -> System.out.println("Không xác định");
        }
    }
}
