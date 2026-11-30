package api;
import model.Customer;
import model.IRoom;
import service.CustomerService;
import service.ReservationService;

import java.util.Collection;
import java.util.List;

public class AdminResource {
    static CustomerService customerServiceInstance = CustomerService.getInstance();
    static ReservationService reservationServiceInstance = ReservationService.getInstance();
    public final static Customer getCustomer(String email) {
        return customerServiceInstance.getCustomer(email);
    }
    public final static void addRoom(List<IRoom> rooms){
        for (IRoom room : rooms) {
            reservationServiceInstance.addRoom(room);
        }
    }
    public final static Collection<IRoom> getAllRooms(){
        return reservationServiceInstance.getRooms();
    }
    public final static Collection<Customer> getAllCustomers(){
        return customerServiceInstance.getAllCustomers();
    }
    public final static void displayAllReservations(){
        reservationServiceInstance.printAllReservation();
    }
}
