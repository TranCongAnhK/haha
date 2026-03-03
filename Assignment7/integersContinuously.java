
package Assignment7;
    import java.util.Scanner;
    import java.util.ArrayList;
public class integersContinuously {
    public static void main(String[] args) {
        Scanner A = new Scanner(System.in);
        ArrayList<Integer> todolist = new ArrayList<>();
        int sum =0;
                 System.out.println("Nhap phan tu: ");
                 int a=0;
        while(true){
            a = A.nextInt();
            if (a == -1){
            break;
            }
            todolist.add(a);
            sum += a;
        }
        System.out.println("Cac so da nhap: "+todolist);
        System.out.println("Tong: "+sum);
    }
}
