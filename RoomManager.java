import java.io.*;
import java.util.Scanner;

public class RoomManager implements Manageable {
    private Room[] rooms = new Room[100];
    private int count = 0;
    private Scanner input = new Scanner(System.in);
    private final String FILE = "rooms.txt";

    public RoomManager() { 
        load(); 
    }

    @Override
    public void add() {
        int rn = (count == 0) ? 1 : rooms[count - 1].getRoomNo() + 1;
        System.out.println("Room ID: " + rn + " (auto-generated)");

        System.out.print("Capacity: ");
        int c = input.nextInt();

        rooms[count++] = new Room(rn, c, 0);
        save();
        System.out.println("Room added successfully!");
    }

    @Override
    public void view() {
        if(count == 0){
            System.err.println("No rooms added!");
            return;
        }
        for (int i = 0; i < count; i++)
            System.out.println(rooms[i]);
    }

    @Override
    public void update() {
        System.out.print("Room No: ");
        int rn = input.nextInt();
        input.nextLine();
        for (int i = 0; i < count; i++) {
            if (rooms[i].getRoomNo() == rn) {
                System.out.print("New Capacity: ");//2 3
                int newCapacity = input.nextInt();
                input.nextLine();
                if (newCapacity < rooms[i].getOccupied()) {
                    System.out.println("Cannot reduce capacity below current occupied: " + rooms[i].getOccupied());
                    return;
                }
                rooms[i].setCapacity(newCapacity);
                save();
                System.out.println("Room updated successfully!");
                return;
            }
        }
        System.out.println("Room not found!");
    }

    @Override
    public void delete() {
        System.out.print("Room No: ");
        int rn = input.nextInt();
        input.nextLine(); 
        for (int i = 0; i < count; i++) {
            if (rooms[i].getRoomNo() == rn) {
                if (rooms[i].getOccupied() > 0) {
                    System.out.println("Cannot delete: room has students assigned!");
                    return;
                }
                for (int j = i; j < count - 1; j++)
                    rooms[j] = rooms[j + 1];
                count--;
                save();
                System.out.println("Room deleted successfully!");
                return;
            }
        }
        System.out.println("Room not found!");
    }

    public boolean isRoomExists(int roomNo) {
        for (int i = 0; i < count; i++)
            if (rooms[i].getRoomNo() == roomNo)
                return true;
        return false;
    }

    public boolean isRoomAvailable(int roomNo) {
        for (int i = 0; i < count; i++) {
            if (rooms[i].getRoomNo() == roomNo)
                return rooms[i].isAvailable();
        }
        return false;
    }

    public void incrementOccupied(int roomNo) {
        for (int i = 0; i < count; i++) {
            if (rooms[i].getRoomNo() == roomNo) {
                rooms[i].setOccupied(rooms[i].getOccupied() + 1);
                save();
                return;
            }
        }
    }

    public void decrementOccupied(int roomNo) {
        for (int i = 0; i < count; i++) {
            if (rooms[i].getRoomNo() == roomNo) {
                rooms[i].setOccupied(rooms[i].getOccupied() - 1);
                save();
                return;
            }
        }
    }

    private void load() {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] d = line.split(",");
                rooms[count++] = new Room(
                        Integer.parseInt(d[0]),  
                        Integer.parseInt(d[1]),   
                        Integer.parseInt(d[2])    
                );
            }
        } catch (Exception ignored) {}
    }

    private void save() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE))) {
            for (int i = 0; i < count; i++)
                pw.println(rooms[i].toFileString());
        } catch (Exception ignored) {}
    }

    public int getCount() {
        return count;
    }
}
