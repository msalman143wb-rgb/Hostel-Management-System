public class Complaint {
    private int id;
    private int studentId;
    private String description;
    private String status;

    Complaint(int iD, int studentID, String Description, String Status) {
        id = iD;
        studentId = studentID;
        description = Description;
        status = Status;
    }
    int getId() {
        return id;
    }

    void setId(int id) {
        this.id = id;
    }

    int getStudentId() {
        return studentId;
    }
    void setStudentId(int studentId) {
        this.studentId = studentId;
    }
    String getDescription() {
        return description;
    }
    void setDescription(String description) {
        this.description = description;
    }
    String getStatus() {
        return status;
    }
    void setStatus(String status) {
        this.status = status;
    }
    public String toFileString() {
        return id + "," + studentId + "," + description.replace(",", ";") + "," + status;
    }

    @Override
    public String toString() {
        return "ID: " + id + ", Student ID: " + studentId + ", Description: " + description + ", Status: " + status;
    }

}
