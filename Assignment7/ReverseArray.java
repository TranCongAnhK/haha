
package Assignment7;
import java.util.Scanner;
import java.util.Arrays;
public class ReverseArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.print("Nhap n: ");
        int n = sc.nextInt();
        
        int[] Mang = new int[n];
        
        for (int i =0; i<n; i++){
            System.out.println("Nhap phan tu thu"+(i+1)+": ");
            Mang[i] = sc.nextInt();
        }
        
        for (int i =0; i< Mang.length /2; i++){
        int temp = Mang[i];
        Mang[i] = Mang[n-i-1];
        Mang[n-i-1] = temp;
        }
        
        for (int x : Mang){
            System.out.println(x+" ");
        }
    }
}
