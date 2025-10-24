package part5.arrays;

import java.util.Scanner;

public class Example58LastMaxIndex {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        int max = Integer.MIN_VALUE, index = -1;
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
            if (a[i] >= max) {
                max = a[i];
                index = i;
            }
        }
        System.out.println(index);
    }
}