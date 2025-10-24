package part5.arrays;

import java.util.Scanner;

public class Example48ArrayInputPrint {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] a = new int[5];

        for (int i = 0; i < 5; i++) {
            System.out.print("Nhập phần tử thứ " + (i + 1) + ": ");
            a[i] = sc.nextInt();
        }

        System.out.print("Mảng vừa nhập: ");
        for (int i = 0; i < 5; i++) {
            System.out.print(a[i] + " ");
        }
    }
}