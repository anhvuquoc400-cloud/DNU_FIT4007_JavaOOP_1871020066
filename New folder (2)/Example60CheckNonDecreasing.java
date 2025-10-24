package part5.arrays;

import java.util.Scanner;

public class Example60CheckNonDecreasing {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        boolean isNonDecreasing = true;
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
            if (i > 0 && a[i] < a[i - 1]) {
                isNonDecreasing = false;
            }
        }
        System.out.println(isNonDecreasing ? "YES" : "NO");
    }
}