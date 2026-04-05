public class Student extends Person{
    private String rollNo;
    private int roomNo;
    Student(int id, String name, String rolNo, int romNo) {
        super(id, name);
        rollNo = rolNo;
        roomNo = romNo;
    }
    String getRollNo(){ 
        return rollNo; 
    }
    void setRollNo(String rolNo){ 
        rollNo = rolNo; 
    }
    int getRoomNo(){ 
        return roomNo; 
    }
    void setRoomNo(int romNo){ 
        roomNo = romNo; 
    }
    @Override
    String toFileString() {
        return getId()+ "," + getName() + ","+ rollNo + "," + roomNo;
    }
    @Override
    public String toString() {
        return "Student Id. : " + getId() +", Name : "+getName() + ", Roll No. : " + rollNo + ", Room No. : " + roomNo;
    }

}
