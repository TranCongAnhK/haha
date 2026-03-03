
package Assignment7;
    import java.util.Scanner;
public class SearchX {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int [] Mang = {5,5,2,3,4,5,9,10};
        int count= 0;
        System.out.println("Enter x: ");
        int a = sc.nextInt();
        
        for (int x : Mang){
        if (x == a){
        count++;
        }
       
        }
        System.out.println("the number "+a+" appears "+count+" times");
    }
}
