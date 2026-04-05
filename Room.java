public class Room {
    private int roomNo;
    private int capacity;
    private int occupied;
    Room(int romNo, int Capacity, int Occupied) {
        roomNo = romNo;
        capacity = Capacity;
        occupied = Occupied;
    }
    int getRoomNo() {
        return roomNo;
    }

    int getCapacity() {
        return capacity;
    }

    int getOccupied() {
        return occupied;
    }
    void setRoomNo(int romNo) {
        roomNo = romNo;
    }

    void setCapacity(int Capacity) {
        capacity = Capacity;
    }

    void setOccupied(int Occupied) {
        occupied = Occupied;
    }
    boolean isAvailable() {
        return occupied < capacity;
    }
    String toFileString() {
        return roomNo + "," + capacity + "," + occupied;
    }
    @Override
    public String toString() {
        return "Room No: " + roomNo + ", Capacity: " + capacity + ", Occupied: " + occupied;
    }
}
