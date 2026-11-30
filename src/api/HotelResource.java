package api;
import model.Customer;
import model.IRoom;
import java.util.Collection;
import java.util.Date;
import model.Reservation;
import service.CustomerService;
import service.ReservationService;

public class HotelResource {
    static CustomerService customerServiceInstance = CustomerService.getInstance();
    static ReservationService reservationServiceInstance = ReservationService.getInstance();
    public final static Customer getCustomer(String email) {
        return customerServiceInstance.getCustomer(email);
    }
    public final static void createACustomer(String email, String firstName, String lastName) {
        customerServiceInstance.addCustomer(email, firstName, lastName);
    }
    public final static IRoom getRoom(String roomNumber) {
        return reservationServiceInstance.getARoom(roomNumber);
    }
    public final static Reservation bookARoom(String customerEmail, IRoom room, Date checkInDate, Date checkOutDate) {
        return reservationServiceInstance.reserveARoom(getCustomer(customerEmail),room, checkInDate, checkOutDate);
    }
    public final static Collection<Reservation> getCustomerReservations(String customerEmail) {
        return reservationServiceInstance.getCustomersReservations(getCustomer(customerEmail));
    }
    public final static Collection<IRoom> findARoom(Date checkIn, Date checkOut) {
        return reservationServiceInstance.findRooms(checkIn, checkOut);
    }
}
