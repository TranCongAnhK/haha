
package Assignment7;
    import java.util.Scanner;
    import java.util.ArrayList;
public class EvenNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.print("Nhap n: ");
        int n = sc.nextInt();
        int[] Mang = new int[n];
        ArrayList<Integer> toDoList = new ArrayList<>();
        
        for (int i =0; i<n; i++){
            System.out.print("Nhap phan tu thu "+(i+1)+": ");
            Mang[i] = sc.nextInt();
        }
        
        for (int num : Mang){
        if (num %2 ==0){
        toDoList.add(num);
        }
        }
        
        for (int x: toDoList){
            System.out.print(x+ " ");
        }
    }
}
