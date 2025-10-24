import java.util.Scanner;

public class bai46 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap ten: ");
        String ten = sc.nextLine();

        for (int i = 0; i < ten.length(); i++) {
            System.out.println(ten.charAt(i));
        }
    }
}
