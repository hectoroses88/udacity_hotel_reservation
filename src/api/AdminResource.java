package api;
import model.Customer;
import model.IRoom;
import service.CustomerService;
import service.ReservationService;

import java.util.Collection;
import java.util.List;

public class AdminResource {
    private static AdminResource instance = null;
    public final static Customer getCustomer(String email) {
        return CustomerService.getCustomer(email);
    }
    public final static void addRoom(List<IRoom> rooms){
        for (IRoom room : rooms) {
            ReservationService.addRoom(room);
        }
    }
    public final static Collection<IRoom> getAllRooms(){
        return ReservationService.getRooms();
    }
    public final static Collection<Customer> getAllCustomers(){
        return CustomerService.getAllCustomers();
    }
    public final static void displayAllReservations(){
        ReservationService.printAllReservation();
    }
}
