package api;
import model.Customer;
import model.IRoom;

import java.util.Collection;
import java.util.Date;
import model.Reservation;
import service.CustomerService;
import service.ReservationService;

public class HotelResource {
    private static HotelResource instance = null;
    public final static Customer getCustomer(String email) {
        return CustomerService.getCustomer(email);
    }
    public final static void createACustomer(String email, String firstName, String lastName) {
        CustomerService.addCustomer(email, firstName, lastName);
    }
    public final static IRoom getRoom(String roomNumber) {
        return ReservationService.getARoom(roomNumber);
    }
    public final static Reservation bookARoom(String customerEmail, IRoom room, Date checkInDate, Date checkOutDate) {
        return ReservationService.reserveARoom(getCustomer(customerEmail),room, checkInDate, checkOutDate);
    }
    public final static Collection<Reservation> getCustomerReservations(String customerEmail) {
        return ReservationService.getCustomersReservations(getCustomer(customerEmail));
    }
    public final static Collection<IRoom> findARoom(Date checkIn, Date checkOut) {
        return ReservationService.findRooms(checkIn, checkOut);
    }
}
