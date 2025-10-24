import java.util.Scanner;

public class bai30 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap ky tu (N/S/E/W): ");
        char c = sc.next().toUpperCase().charAt(0);

        switch (c) {
            case 'N' -> System.out.println("Bắc");
            case 'S' -> System.out.println("Nam");
            case 'E' -> System.out.println("Tây");
            case 'W' -> System.out.println("Đông");
            default -> System.out.println("Không xác định hướng");
        }
    }
}
