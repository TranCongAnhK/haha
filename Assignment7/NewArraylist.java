package Assignment7;
import java.util.ArrayList;

public class NewArraylist {
    public static void main(String[] args) {
        ArrayList<Integer> number = new ArrayList<>();
        number.add(1);
        number.add(2);
        number.add(5);
        number.add(2);
        System.out.println("Cac so vua nhap: " + number);
        ArrayList<Integer> todolist = new ArrayList<>();
        for (int i = 0; i < number.size(); i++) {
            int value = number.get(i);
            boolean daCo = false;
            for (int j = 0; j < todolist.size(); j++) {
                if (todolist.get(j) == value) {
                    daCo = true;
                    break;
                }
            }
            if (!daCo) {
                todolist.add(value);
            }
        }

        System.out.println("Danh sach sau khi xoa trung lap: " + todolist);
    }
}
