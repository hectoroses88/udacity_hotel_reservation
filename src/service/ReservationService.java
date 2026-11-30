package service;

import model.Customer;
import model.IRoom;
import model.Reservation;
import model.Room;

import java.util.Collection;
import java.util.Date;

public class ReservationService {
    public void addRoom(IRoom room) { //TODO IRoom is an interface - REVIEW
    }
    public IRoom getARoom(String roomId) { //TODO IRoom is an interface - REVIEW
        return null;
    }
    public Reservation reserveARoom(Customer customer, IRoom room, Date checkInDate, Date checkOutDate) {
        return null;
    }
    public Collection<IRoom> findRooms(Date checkInDate, Date checkOutDate) {
        return null;
    }
    public Collection<Reservation> getCustomersReservations(Customer customer) {
        return null;
    }
    public void printAllReservation() {

    }
    //TODO PENDING
    //Create "Collections" to store and retrieve a Reservation
    //Provide a "static" reference
}
