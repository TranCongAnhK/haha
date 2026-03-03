/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Assignment7;
    import java.util.Scanner;
    import java.util.ArrayList;
import java.util.Arrays;
public class SortAndSearch {
    public static void main(String[] args) {
        Scanner A = new Scanner (System.in);
        System.out.print("Nhap n: ");
        int a = A.nextInt();
        int[] array = new int[a];
        int count =0;
        
        for (int i =0; i<a; i++){
            System.out.println("Nhap phan tu: ");
            array[i] = A.nextInt();
        }
        Arrays.sort(array);
        System.out.println("Mang sau khi sap xep: ");
        for (int i =0; i<a; i++){
            System.out.println(array[i]+" ");
        }
        System.out.print("Nhap so can tim: ");
        int n = A.nextInt();
        int soCanTim = -1;
        for (int i= 0; i<array.length; i++ ){
        if (array[i] ==  n){
        soCanTim = i;
        break;
        }
       }
        if (soCanTim != -1){
            System.out.println("So "+n+" dc tim thay o vi tri thu: "+soCanTim);
        }else{
            System.out.println("So "+n+" Khong duoc tim thay");
        }
    }
}
