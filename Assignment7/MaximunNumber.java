
package Assignment7;
    import java.util.Scanner;
public class MaximunNumber {
     public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
         System.out.print("Nhap n: ");
         int n = sc.nextInt();
         
         int[] Mang = new int [n];
         
         for (int i =0; i< n; i++){
             System.out.print("Nhap phan tu thu "+ (i+1)+ ": ");
             Mang[i] = sc.nextInt();
         }
         
         int max = Mang[0];
         int min = Mang[0];
         
         for (int i =0; i<n; i++){
         if (Mang[i] > max){
         max = Mang[i];
         }
         }
         
         for (int i =0; i<n; i++){
         if (Mang[i] < min){
         min = Mang[i];
         }
         }
         
         System.out.println("Gia tri lon nhat: "+ max);
         System.out.println("Gia tri nho nhat: "+min);
    }
}
