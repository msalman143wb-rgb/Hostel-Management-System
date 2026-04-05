import java.util.Scanner;

public class Hostel_Management_System {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        boolean loop=true;
        RoomManager room = new RoomManager();
        StudentManager student = new StudentManager(room);
        Manageable complaint = new ComplaintManager(student);
        System.out.println("\n\n\t      Welcome to Hostel Management System");
        System.out.println("\n1 ->Student Management 2 ->Room Management 3 ->Complaint Management 0 ->Exit");
        System.out.print("Enter Your Choice : ");
        int ch = input.nextInt();
        while (loop) {
            if (ch == 0) loop=false;

            System.out.println("1 ->Add 2 ->View 3 ->Update 4 ->Delete");
            System.out.print("Enter Your Choice : ");
            int op = input.nextInt();

            Manageable m = (ch == 1) ? student :
                           (ch == 2) ? room : complaint;
            switch (op) {
                case 1:
                    m.add();
                    break;
                case 2:
                    m.view();
                    break;
                case 3:
                    m.update();
                    break;
                case 4:
                    m.delete();
                    break;
            
                default:
                    System.out.println("!!!Invalid Choice Selected ");
                    break;
            }
            System.out.println("\n1 ->Student Management 2 ->Room Management 3 ->Complaint Management 0 ->Exit");
            System.out.print("Enter Your Choice : ");
            ch = input.nextInt();
            if (ch == 0) loop=false;
        }
        input.close();
    }
}
