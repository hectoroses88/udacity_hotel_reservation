package model;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class Reservation {
    private Customer customer;
    private IRoom room;
    private Date checkInDate;
    private Date checkOutDate;
    SimpleDateFormat sdf = new SimpleDateFormat("E MMM dd yyyy", Locale.ENGLISH);

    public Reservation(Customer customer, IRoom room, Date checkInDate, Date checkOutDate) {
        this.customer = customer;
        this.room = room;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
    }
    public final Customer getCustomer() {
        return customer;
    }
    public final void setCustomer(Customer customer) {
        this.customer = customer;
    }
    public final IRoom getRoom() {
        return room;
    }
    public final void setRoom(IRoom room) {
        this.room = room;
    }
    public final Date getCheckInDate() {
        return checkInDate;
    }
    public final void setCheckInDate(Date checkInDate) {
        this.checkInDate = checkInDate;
    }
    public final Date getCheckOutDate() {
        return checkOutDate;
    }
    public final void setCheckOutDate(Date checkOutDate) {
        this.checkOutDate = checkOutDate;
    }
    @Override
    public String toString() {
        return this.customer.getFirstName() + " " + this.customer.getLastName() + "\n" +
                "Room: " + this.room.getRoomNumber() + " - " + this.room.getRoomType() + " bed \n" +
                "Price: $" + this.room.getRoomPrice() + " price per night \n" +
                "Checkin Date: " + sdf.format(this.checkInDate) + "\n" +
                "Checkout Date: " + sdf.format(this.checkOutDate) + "\n";
    }
}
