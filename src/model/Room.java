package model;

public class Room implements IRoom {
    private String roomNumber;
    protected Double price;
    private RoomType enumeration;

    public Room(String roomNumber, Double price, RoomType enumeration) {
        this.roomNumber = roomNumber;
        this.price = price;
        this.enumeration = enumeration;
    }
    public final String getRoomNumber() {
        return this.roomNumber;
    }
    public final void setRoomPrice(String roomNumber) {
        this.roomNumber = roomNumber;
    }
    public final String getRoomPrice(){
        return String.valueOf(this.price);
    }
    public final void setRoomPrice(Double price) {
        this.price = price;
    }
    public final String getRoomType(){
        return this.enumeration.toString();
    }
    public final void setRoomType(RoomType enumeration) {
        this.enumeration = enumeration;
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
        return "Customer: {" +
                "roomNumber='" + this.roomNumber + '\'' +
                ", price='" + this.price + '\'' +
                ", enumeration='" + this.enumeration.toString() + '\'' +
                '}';
    }
}
