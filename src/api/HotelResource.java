package api;
import model.Customer;
import model.IRoom;

import java.util.Collection;
import java.util.Date;
import model.Reservation;

public class HotelResource {
    //The hotel reservation application will have two resources, the HotelResource intended for public usage and the AdminResource intended for the hotel staff only.
    static HotelResource instance; //TODO REVIEW Provide a static reference
    public Customer getCustomer(String email) {
        return null;
    }
    public void createACustomer(String email, String firstName, String lastName) {

    }
    public IRoom getRoom(String roomNumber) {
        return null;
    }
    public Reservation bookARoom(String customerEmail, IRoom room, Date checkInDate, Date checkOutDate) {
        return null;
    }
    public Collection<Reservation> getCustomerReservations(String customerEmail) {
        return null;
    }
    public Collection<IRoom> findARoom(Date checkIn, Date checkOut) {
        return null;
    }
}
