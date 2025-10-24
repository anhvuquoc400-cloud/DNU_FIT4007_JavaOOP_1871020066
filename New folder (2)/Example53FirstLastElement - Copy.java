package part5.arrays;

import java.util.Scanner;

public class Example53FirstLastElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        System.out.println(a[0]);
        System.out.println(a[n - 1]);
    }
}