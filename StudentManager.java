import java.io.*;
import java.util.Scanner;

public class StudentManager implements Manageable {
    Student[] students = new Student[100];
    int count = 0;
    Scanner input = new Scanner(System.in);
    final String FILE = "students.txt";
    
    RoomManager roomManager;

    StudentManager(RoomManager roomManager) {
        this.roomManager = roomManager;
        load();
    }

     @Override
    public void add() {
            if (roomManager.getCount() == 0) {
                System.out.println("No rooms have been added yet! Cannot assign a room.");
                return; 
            }
        int id;
        if (count == 0) id = 1;//2
        else id = students[count-1].getId() + 1;//3

        System.out.println("Student ID: " + id + " (auto-generated)");
        System.out.print("Name: ");
        String name = input.nextLine();
        System.out.print("Roll No: ");
        String rollNo = input.nextLine();

        int roomNo;
        while (true) {
            System.out.print("Room No: ");
            roomNo = input.nextInt();
            if (roomManager.isRoomExists(roomNo)) {
                if (roomManager.isRoomAvailable(roomNo)) {
                    break; 
                } else {
                    System.out.println("Room is full. Choose another room.");
                }
            } else {
                 System.out.println("Room does not exist. Enter a valid room number.");
            }
        }

        students[count++] = new Student(id, name, rollNo, roomNo);
        roomManager.incrementOccupied(roomNo);//->2,2
        save();
    }
    @Override
    public void view() {
        if (count == 0) {
            System.err.println("No students added yet!");
            return;
        }
        for (int i = 0; i < count; i++)
            System.out.println(students[i]);
    }

    @Override
    public void update() {
        System.out.print("Enter Student ID to update: ");
        int id = input.nextInt();

        for (int i = 0; i < count; i++) {
            if (students[i].getId() == id) {
                System.out.println("Current Name: " + students[i].getName());
                System.out.print("New Name (leave blank to keep): ");
                String name = input.nextLine();
                if (!name.isEmpty()) students[i].setName(name);

                System.out.println("Current Roll No: " + students[i].getRollNo());
                System.out.print("New Roll No (leave blank to keep): ");
                String roll = input.nextLine();
                if (!roll.isEmpty()) students[i].setRollNo(roll);

                System.out.println("Current Room No: " + students[i].getRoomNo());
                System.out.print("New Room No (0 to keep current): ");
                int newRoom = input.nextInt();
                input.nextLine(); 

                if (newRoom != 0) {
                    int oldRoom = students[i].getRoomNo();

                    if (!roomManager.isRoomExists(newRoom)) {
                        System.out.println("Room does not exist. Update aborted.");
                        return;
                    }

                    if (!roomManager.isRoomAvailable(newRoom)) {
                        System.out.println("Room is full. Update aborted.");
                        return;
                    }

                    roomManager.decrementOccupied(oldRoom);
                    roomManager.incrementOccupied(newRoom);
                    students[i].setRoomNo(newRoom);         
                }

                save();
                System.out.println("Student updated successfully!");
                return;
            }
        }
        System.out.println("Student not found!");
}


    @Override
    public void delete() {
        System.out.print("Enter Student ID to delete: ");
        int id = input.nextInt();
        for (int i = 0; i < count; i++) {
            if (students[i].getId() == id) {
                int roomNo = students[i].getRoomNo();      
                roomManager.decrementOccupied(roomNo);
                for (int j = i; j < count - 1; j++)
                    students[j] = students[j + 1];
                count--;
                save();
                return;
            }
        }
        System.out.println("Student not found!");
    }
    boolean isStudentExists(int studentId) {
        for (int i = 0; i < count; i++) {
            if (students[i].getId() == studentId)
                return true;
        }
        return false;
    }
    void load() {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] d = line.split(",");
                students[count++] = new Student(
                        Integer.parseInt(d[0]),
                        d[1],
                        d[2],
                        Integer.parseInt(d[3])
                );
            }
        } catch (Exception ignored) {}
    }

    void save() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE))) {
            for (int i = 0; i < count; i++)
                pw.println(students[i].toFileString());
        } catch (Exception ignored) {}
    }
}

