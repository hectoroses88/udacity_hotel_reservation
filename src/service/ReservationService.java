package service;

import model.Customer;
import model.IRoom;
import model.Reservation;
import model.Room;

import java.text.SimpleDateFormat;
import java.util.*;

public class ReservationService {
    private static ReservationService instance = null;
    private static Set<IRoom> rooms = new HashSet<>();
    private static Set<Reservation> reservations = new HashSet<>();
    private ReservationService() {};
    public static ReservationService getInstance() {
        return instance;
    }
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
            Reservation reservation = new Reservation(customer, room, checkInDate, checkOutDate);
            reservations.add(reservation);
            return reservation;
    }
    public final static Collection<IRoom> findRooms(Date checkInDate, Date checkOutDate) {
        List<String> roomsNumberNotAvailable = new ArrayList<>();
        Set<IRoom> roomsAvailable = new HashSet<>();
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
