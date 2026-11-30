package model;

public class Room implements IRoom {
    private final String roomNumber;
    private final Double price;
    private final RoomType enumeration;

    public Room(String roomNumber, Double price, RoomType enumeration) {
        this.roomNumber = roomNumber;
        this.price = price;
        this.enumeration = enumeration;
    }
    public final String getRoomNumber() {
        return this.roomNumber;
    }
    public final String getRoomPrice(){
        return String.valueOf(this.price);
    }
    public final String getRoomType(){
        return this.enumeration.toString();
    }
    public final String isFree(){
        if (this.price > 0.0){
            return "Not Free";
        } else {
            return "Free";
        }
    }
    @Override
    public String toString() {
        return "Room Number: " + this.roomNumber + ", " + this.enumeration.toString() + " bed, Room Price: $" + this.price ;
    }
}
