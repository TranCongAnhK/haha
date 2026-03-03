/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Assignment7;
    import java.util.Scanner;
    import java.util.Arrays;
public class twoIntegerArrays {
    public static void main(String[] args) {
        int[] Mang1 = {2,4,6};
        int[] Mang2 = {1,3,7};
        System.out.println("Mang1: "+Arrays.toString(Mang1));
        System.out.println("Mang2: "+Arrays.toString(Mang2));
        // GhepMang[ , , , , , ,]
        int[] GhepMang = new int[Mang1.length + Mang2.length];
        
        for (int i =0; i< Mang1.length; i++){
            GhepMang[i] = Mang1[i];
        }
        for (int i =0; i< Mang2.length; i++){
            GhepMang[Mang1.length +i] = Mang2[i];
        }
        System.out.print("-> Mang sau khi ghep: "+Arrays.toString(GhepMang));
    }
}
