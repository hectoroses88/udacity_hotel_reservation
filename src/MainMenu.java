import api.HotelResource;
import model.Customer;
import model.IRoom;
import model.Reservation;

import java.text.SimpleDateFormat;
import java.time.format.DateTimeFormatter;
import java.util.Collection;
import java.util.Date;
import java.util.Calendar;
import java.util.Scanner;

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
                switch (selection) {
                    case 1:
                        findAndReserveARoom();
                        break;
                    case 2:
                        showReservations();
                        break;
                    case 3:
                        createAccountInput();
                        break;
                    case 4:
                        AdminMenu.start();
                        break;
                    case 5:
                        scanner.close();
                        keepRunning = false;
                        System.exit(0);
                        break;
                    default:
                        System.out.println("Please enter a number between 1 and 5");
                }
            } catch (Exception ex) {
                System.out.println("Error - Invalid Input\n");
            }
        }
    }
    public final static void showReservations() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter your email address");
        String email_address = scanner.nextLine();
        Customer customer = HotelResource.getCustomer(email_address);
        if (customer == null) {
            System.out.println("That email is not in the system.");
        } else {
            Collection<Reservation> reservations = HotelResource.getCustomerReservations(email_address);
            for (Reservation reservation : reservations) {
                System.out.println(reservation);
            }
        }
    }
    public final static void findAndReserveARoom() {
        Scanner scanner = new Scanner(System.in);
        SimpleDateFormat formatter = new SimpleDateFormat("MM/dd/yyyy");
        String email;
        boolean keepRunning = true;
        boolean keepRunningBookAnother;
        boolean keepRunningHaveAnAccount;
        Calendar calendar = Calendar.getInstance();
        IRoom room;
        Collection<IRoom> rooms;
        SimpleDateFormat dateFormatter = new SimpleDateFormat("MM/dd/yyyy");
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
                rooms = HotelResource.findARoom(checkInDate, checkOutDate);
                if (rooms.isEmpty()) {
                    System.out.println("There are no rooms available for checkin date "+dateFormatter.format(checkInDate)+" and checkout date "+dateFormatter.format(checkOutDate));
                    calendar.setTime(checkInDate);
                    calendar.add(Calendar.DATE, 7);
                    checkInDate = calendar.getTime();
                    calendar.setTime(checkOutDate);
                    calendar.add(Calendar.DATE, 7);
                    checkOutDate = calendar.getTime();
                    rooms = HotelResource.findARoom(checkInDate, checkOutDate);
                    if (rooms.isEmpty()) {
                        System.out.println("There are no rooms available for the suggested alternative checkin date "+dateFormatter.format(checkInDate)+" and checkout date "+dateFormatter.format(checkOutDate));
                        System.out.println("Exiting the process...");
                        return;
                    }
                    System.out.println("Here are the rooms available for checkin date "+dateFormatter.format(checkInDate)+" and checkout date "+dateFormatter.format(checkOutDate));
                }
                for (IRoom roomItem : rooms) {
                    System.out.println(roomItem);
                }
                keepRunningBookAnother = true;
                while (keepRunningBookAnother) {
                    System.out.println("Would you like to book a room? y/n");
                    String bookYN = scanner.nextLine();
                    if (bookYN.equalsIgnoreCase("y")) {
                        keepRunningBookAnother = false;
                        keepRunningHaveAnAccount = true;
                        while (keepRunningHaveAnAccount) {
                            System.out.println("Do you have an account with us? y/n");
                            String accountYN = scanner.nextLine();
                            if (accountYN.equalsIgnoreCase("y")) {
                                keepRunningHaveAnAccount = false;
                                email = getEmailInput();
                                room = getRoomInput(rooms);
                                Reservation reservation = bookARoom(email, room, checkInDate, checkOutDate);
                                System.out.println(reservation);
                            } else if (accountYN.equalsIgnoreCase("n")) {
                                keepRunningHaveAnAccount = false;
                                System.out.println("Please create an account with us before reserving a room");
                                start();
                            } else {
                                System.out.println("Please insert Y or N");
                            }
                        }
                    } else if (bookYN.equalsIgnoreCase("n")) {
                        keepRunningBookAnother = false;
                        start();
                    } else {
                        System.out.println("Please insert Y or N");
                    }
                }
                keepRunning = false;
            } catch (Exception ex) {
                System.out.println("Error - Invalid Input, Please start again\n");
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
                System.out.println("Error - Invalid Input, Please start again\n");
            }
        }
    }
    public final static String getEmailInput() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Email format: name@domain.com");
        String email = scanner.nextLine();
        Customer customer = HotelResource.getCustomer(email);
        if (customer == null) {
            System.out.println("Invalid email, the user is not in the system.");
            email = getEmailInput();
        }
        return email;
    }
    public final static IRoom getRoomInput(Collection<IRoom> rooms) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("What room number would you like to reserve?");
        int roomNumber = Integer.parseInt(scanner.nextLine());
        IRoom room = HotelResource.getRoom(String.valueOf(roomNumber));
        if (room == null) {
            System.out.println("Invalid room number. The room number is not in the system.");
            room = getRoomInput(rooms);
        } else if (!rooms.contains(room)){
            System.out.println("That room is not available. Please select an available room.");
            room = getRoomInput(rooms);
        }
        return room;
    }
}