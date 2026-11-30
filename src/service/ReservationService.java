package service;

import model.Customer;
import model.IRoom;
import model.Reservation;
import model.Room;

import java.util.Collection;
import java.util.Date;

public class ReservationService {
    private static ReservationService instance = null;
    public final static void addRoom(IRoom room) { //TODO IRoom is an interface - REVIEW
    }
    public final static IRoom getARoom(String roomId) { //TODO IRoom is an interface - REVIEW
        return null;
    }
    public final static Reservation reserveARoom(Customer customer, IRoom room, Date checkInDate, Date checkOutDate) {
        return null;
    }
    public final static Collection<IRoom> findRooms(Date checkInDate, Date checkOutDate) {
        return null;
    }
    public final static Collection<Reservation> getCustomersReservations(Customer customer) {
        return null;
    }
    public final static void printAllReservation() {

    }
    //TODO PENDING
    //Create "Collections" to store and retrieve a Reservation
}
