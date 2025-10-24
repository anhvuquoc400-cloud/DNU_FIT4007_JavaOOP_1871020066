import java.util.Scanner;

public class bai32 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap nam: ");
        int year = sc.nextInt();
        System.out.print("Nhap thang: ");
        int month = sc.nextInt();

        switch (month) {
            case 1, 3, 5, 7, 8, 10, 12 -> System.out.println("Tháng " + month + " có 31 ngày");
            case 4, 6, 9, 11 -> System.out.println("Tháng " + month + " có 30 ngày");
            case 2 -> {
                boolean leap = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
                System.out.println("Tháng 2 năm " + year + " có " + (leap ? 29 : 28) + " ngày");
            }
            default -> System.out.println("Tháng không hợp lệ");
        }
    }
}
