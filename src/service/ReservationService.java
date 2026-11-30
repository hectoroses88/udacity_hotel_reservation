package service;

import model.Customer;
import model.IRoom;
import model.Reservation;
import model.Room;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.List;

public class ReservationService {
    private static ReservationService instance = null;
    static Collection<IRoom> rooms = new ArrayList<>();;
    static Collection<Reservation> reservations = new ArrayList<>();
    public final static void addRoom(IRoom room) {
        rooms.add(room);
    }
    public final static IRoom getARoom(String roomId) {
        for (IRoom room : rooms) {
            if (room.getRoomNumber().equals(roomId)) {
                return room;
            }
        }
        return null;
    }
    public final static Reservation reserveARoom(Customer customer, IRoom room, Date checkInDate, Date checkOutDate) {
        Collection<IRoom> roomsAvailable = new ArrayList<>();
        roomsAvailable = findRooms(checkInDate, checkOutDate);
        SimpleDateFormat formatter = new SimpleDateFormat("MM/dd/yyyy");
        if (roomsAvailable.contains(room)) {
            Reservation reservation = new Reservation(customer, room, checkInDate, checkOutDate);
            reservations.add(reservation);
            return reservation;
        }
        else {
            System.out.println("The room "+ room.getRoomNumber() +" is not available from " + formatter.format(checkInDate) + " to " + formatter.format(checkOutDate));
            return null;
        }
    }
    public final static Collection<IRoom> findRooms(Date checkInDate, Date checkOutDate) {
        List<String> roomsNumberNotAvailable = new ArrayList<>();
        Collection<IRoom> roomsAvailable = new ArrayList<>();
        for (Reservation reservation : reservations) {
            if (
                    (reservation.getCheckInDate().equals(checkInDate) || reservation.getCheckInDate().after(checkInDate)) && (reservation.getCheckInDate().before(checkOutDate)) ||
                    (reservation.getCheckOutDate().equals(checkOutDate) || reservation.getCheckOutDate().before(checkOutDate)) && (reservation.getCheckOutDate().after(checkInDate))
            ) {
                roomsNumberNotAvailable.add(reservation.getRoom().getRoomNumber());
            }
        }
        for (IRoom room : rooms) {
            if (!roomsNumberNotAvailable.contains(room.getRoomNumber())) {
                roomsAvailable.add(room);
            }
        }
        return roomsAvailable;
    }
    public final static Collection<Reservation> getCustomersReservations(Customer customer) {
        Collection<Reservation> reservationsForACustomer = new ArrayList<>();
        for (Reservation reservation : reservations) {
            if (reservation.getCustomer().equals(customer)) {
                reservationsForACustomer.add(reservation);
            }
        }
        return reservationsForACustomer;
    }
    public final static void printAllReservation() {
        for (Reservation reservation : reservations) {
            System.out.println(reservation);
        }
    }
    public static Collection<IRoom> getRooms() {
        return rooms;
    }
}
