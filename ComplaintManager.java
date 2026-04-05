import java.io.*;
import java.util.Scanner;

public class ComplaintManager implements Manageable {
    private Complaint[] complaints = new Complaint[100];
    private int count = 0;
    private Scanner input = new Scanner(System.in);
    private final String FILE = "complaints.txt";

    private StudentManager studentManager;

    public ComplaintManager(StudentManager sm) {
        this.studentManager = sm;
        load();
    }

    @Override
    public void add() {
        
        if (studentManager.count == 0) {
            System.out.println("No students registered yet! Cannot add complaint.");
            return;
        }

        int id = (count == 0) ? 1 : complaints[count - 1].getId() + 1;
        System.out.println("Complaint ID: " + id + " (auto-generated)");

        int studentId;
        while (true) {
            System.out.print("Student ID: ");
            studentId = input.nextInt();
            input.nextLine();
            if (!studentManager.isStudentExists(studentId)) {
                System.out.println("Invalid Student ID. Try again.");
            } else {
                break;
            }
        }

        System.out.print("Description: ");
        String desc = input.nextLine();

        complaints[count++] = new Complaint(id, studentId, desc, "Pending");
        save();
        System.out.println("Complaint added successfully!");
    }

    @Override
    public void view() {
        if (count == 0) {
            System.out.println("No complaints registered yet!");
            return;
        }
        System.out.println("----- Complaints List -----");
        for (int i = 0; i < count; i++) {
            System.out.println(complaints[i]);
        }
    }

    @Override
    public void update() {
        if (count == 0) {
            System.out.println("No complaints to update!");
            return;
        }

        System.out.print("Enter Complaint ID to update: ");
        int id = input.nextInt();
        input.nextLine();
        for (int i = 0; i < count; i++) {
            if (complaints[i].getId() == id) {
                System.out.println("Current Status: " + complaints[i].getStatus());
                System.out.print("New Status (Pending / Resolved): ");
                String status = input.nextLine();

                complaints[i].setStatus(status);
                save();
                System.out.println("Complaint updated successfully!");
                return;
            }
        }
        System.out.println("Complaint not found!");
    }

    @Override
    public void delete() {
        if (count == 0) {
            System.out.println("No complaints to delete!");
            return;
        }

        System.out.print("Enter Complaint ID to delete: ");
        int id = input.nextInt();

        for (int i = 0; i < count; i++) {
            if (complaints[i].getId() == id) {
                for (int j = i; j < count - 1; j++) {
                    complaints[j] = complaints[j + 1];
                }
                count--;
                save();
                System.out.println("Complaint deleted successfully!");
                return;
            }
        }
        System.out.println("Complaint not found!");
    }

    public boolean isComplaintExists(int complaintId) {
        for (int i = 0; i < count; i++)
            if (complaints[i].getId() == complaintId) return true;
        return false;
    }

    private void load() {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] d = line.split(",", 4); 
                if (d.length == 4) {
                    int id = Integer.parseInt(d[0]);
                    int studentId = Integer.parseInt(d[1]);
                    String desc = d[2];
                    String status = d[3];
                    complaints[count++] = new Complaint(id, studentId, desc, status);
                }
            }
        } catch (Exception ignored) {}
    }

    private void save() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE))) {
            for (int i = 0; i < count; i++)
                pw.println(complaints[i].toFileString());
        } catch (Exception ignored) {}
    }

    public int getCount() {
        return count;
    }
}
