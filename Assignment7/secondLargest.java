/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Assignment7;
import java.util.Scanner;
import java.util.Arrays;
public class secondLargest {
    public static void main(String[] args) {
       Scanner A = new Scanner (System.in);
        System.out.print("Nhap n: ");
        int n = A.nextInt();
        
        int[] Mang = new int[n];
        
        for (int i =0; i<n; i++){
            System.out.print("Nhap phan tu thu "+(i+1)+ ": ");
            Mang[i] = A.nextInt();   
        }
        System.out.println("Mang vua nhap: "+Arrays.toString(Mang));
        int max = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;
        
        for (int num : Mang){
        if (num > max){
        second = max;
        max = num;
        }else if (second < num && second < max)
            second = num;
        }
        System.out.println("Maximum number: "+max);
        System.out.println("Second number: "+second);
        
    }
}
