
package Assignment7;
    import java.util.Scanner;
    import java.util.ArrayList ; 
public class ToDoList {
    public static void main(String[] args) {
        ArrayList<String> todolist = new ArrayList<>();
        Scanner A = new Scanner(System.in);
        int choice;
        
        do{
        System.out.println("- Add a jod: ");
        System.out.println("- View the list of tasks: ");
        System.out.println("- Delete the job by position");
        System.out.println("- escape: ");
        System.out.print("- Enter: ");
        choice = A.nextInt();
        A.nextLine();
        
        switch (choice){
            case 1: 
                System.out.println("- Add a job: ");
                String task = A.nextLine();
                todolist.add(task);
                System.out.println("-> Da them thanh cong");
                break;
            case 2: 
                if (todolist.isEmpty()){
                    System.out.println("-> Danh sach rong");
                }else{
                    System.out.println("Danh sach cong viec: ");
                    for (int i =0; i< todolist.size(); i++){
                        System.out.println((i+1)+". "+todolist.get(i));
                    }
                }
            case 3: 
                System.out.println("Nhap vi tri muon xoa: ");
                int index = A.nextInt();
                if (index >0 && index <= todolist.size()){
                todolist.remove(index-1);
                    System.out.println("Da xoa cong viec.");
                }else{
                    System.out.println("Vi tri khong hop le");
                }
                break;
        }
    }while(choice !=4 );
        A.close(); 
    }
}
