package Assignment7;

import java.util.Scanner;
import java.util.Arrays;

public class SwapTwoArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap so phan tu cua mang: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Nhap phan tu thu " + (i + 1) + ": ");
            arr[i] = sc.nextInt();
        }

        System.out.println("Mang ban dau: " + Arrays.toString(arr));

        System.out.print("Nhap chi so thu nhat: ");
        int idx1 = sc.nextInt();
        System.out.print("Nhap chi so thu hai: ");
        int idx2 = sc.nextInt();

        if (idx1 >= 0 && idx1 < n && idx2 >= 0 && idx2 < n) {
           
            int temp = arr[idx1];
            arr[idx1] = arr[idx2];
            arr[idx2] = temp;

            System.out.println("Mang sau khi hoan doi: " + Arrays.toString(arr));
        } else {
            System.out.println("Chi so khong hop le!");
        }

        sc.close();
    }
}

