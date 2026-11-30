import api.HotelResource;
import model.Customer;
import model.IRoom;
import model.Reservation;

import java.text.SimpleDateFormat;
import java.util.Collection;
import java.util.Date;
import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import static api.HotelResource.*;

public class MainMenu {
    public static void main(String[] args) {
        start();
    }
    public final static void start() {
        boolean keepRunning = true;
        while (keepRunning) {
            Scanner scanner = new Scanner(System.in);
            try {
                System.out.println("Welcome to the Hotel Reservation Application");
                System.out.println();
                System.out.println("------------------------------------------------------");
                System.out.println("1. Find and reserve a room");
                System.out.println("2. See my reservations");
                System.out.println("3. Create an account");
                System.out.println("4. Admin");
                System.out.println("5. Exit");
                System.out.println("------------------------------------------------------");
                System.out.println("Please select a number for the menu option");
                int selection = Integer.parseInt(scanner.nextLine());
                if (selection == 1) {
                    findAndReserveARoom();
                } else if (selection == 2) {
                    showReservations();
                } else if (selection == 3) {
                    createAccountInput();
                } else if (selection == 4) {
                    AdminMenu.start();
                } else if (selection == 5) {
                    scanner.close();
                    keepRunning = false;
                    System.exit(0);
                } else {
                    System.out.println("Please enter a number between 1 and 5");
                }
            } catch (Exception ex) {
                System.out.println("\n Error - Invalid Input\n");
            }
        }
    }
    public final static void showReservations() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter your email address");
        String email_address = scanner.nextLine();
        Collection<Reservation> reservations = HotelResource.getCustomerReservations(email_address);
        for (Reservation reservation : reservations) {
            System.out.println(reservation);
        }
    }
    public final static void findAndReserveARoom() {
        Scanner scanner = new Scanner(System.in);
        SimpleDateFormat formatter = new SimpleDateFormat("MM/dd/yyyy");
        boolean keepRunning = true;
        while (keepRunning) {
            try {
                System.out.println("Enter CheckIn Date mm/dd/yyyy example 01/01/2020");
                String checkInDateString = scanner.nextLine();
                Date checkInDate = formatter.parse(checkInDateString);
                if (checkInDate.before(new Date())) {
                    System.out.println("Please insert a date from today");
                    throw new IllegalArgumentException("Date cannot be in the past");
                }
                System.out.println("Enter CheckOut Date mm/dd/yyyy example 01/01/2020");
                String checkOutDateString = scanner.nextLine();
                Date checkOutDate = formatter.parse(checkOutDateString);
                if (!checkOutDate.after(checkInDate)) {
                    System.out.println("Please insert a valid date range.");
                    throw new IllegalArgumentException("Date cannot be the same as check in date or before");
                }
                // CALL METHOD TO SHOW ROOMS AVAILABLE
                Collection<IRoom> rooms = HotelResource.findARoom(checkInDate, checkOutDate);
                for (IRoom room : rooms) {
                    System.out.println(room);
                }
                // Room Number: 100 Single Room Price: $135.0
                System.out.println("Would you like to book a room? y/n");
                String bookYN = scanner.nextLine();
                if (bookYN.equalsIgnoreCase("y")) {
                    System.out.println("Do you have an account with us? y/n");
                    String accountYN = scanner.nextLine();
                    if (accountYN.equalsIgnoreCase("y")) {
                        System.out.println("Enter Email format: name@domain.com");
                        String email = scanner.nextLine();
                        System.out.println("What room number would you like to reserve?");
                        int roomNumber = Integer.parseInt(scanner.nextLine());
                        //CALL METHOD TO FIND AND RESERVE A ROOM
                        IRoom room = HotelResource.getRoom(String.valueOf(roomNumber));
                        Reservation reservation = bookARoom(email, room, checkInDate, checkOutDate);
                        System.out.println(reservation);
                        //Jeff Phillips
                        //Room: 100 - Single bed
                        //Price: $135.0 price per night
                        //Checkin Date: Sun Jan 10 2021
                        //Checkout Date: Wed Jan 20 2021
                    } else if (accountYN.equalsIgnoreCase("n")) {
                        System.out.println("Please create an account with us before reserving a room");
                        start();
                    } else {
                        System.out.println("Please insert Y or N");
                        throw new IllegalArgumentException();
                    }
                } else if (bookYN.equalsIgnoreCase("n")) {
                    start();
                } else {
                    System.out.println("Please insert Y or N");
                    throw new IllegalArgumentException();
                }
                keepRunning = false;
            } catch (Exception ex) {
                System.out.println("\n Error - Invalid Input, Please start again\n");
            }
        }
    }

    public final static void createAccountInput() {
        Scanner scanner = new Scanner(System.in);
        boolean keepRunning = true;
        while (keepRunning) {
            try {
                System.out.println("Enter Email format: name@domain.com");
                String email = scanner.nextLine();
                System.out.println("First Name");
                String firstName = scanner.nextLine();
                System.out.println("Last Name");
                String lastName = scanner.nextLine();
                createACustomer(email, firstName, lastName);
                Customer CustomerInfo = getCustomer(email);
                System.out.println(CustomerInfo);
                keepRunning = false;
            } catch (Exception ex) {
                System.out.println("\n Error - Invalid Input, Please start again\n");
            }
        }
    }
}