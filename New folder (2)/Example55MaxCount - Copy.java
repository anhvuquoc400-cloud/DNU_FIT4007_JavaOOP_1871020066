package part5.arrays;

import java.util.Scanner;

public class Example55MaxCount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        int max = Integer.MIN_VALUE, count = 0;
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
            if (a[i] > max) {
                max = a[i];
                count = 1;
            } else if (a[i] == max) {
                count++;
            }
        }
        System.out.println(max);
        System.out.println(count);
    }
}