import api.AdminResource;
import model.*;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Scanner;

public class AdminMenu {
    public final static void start() {
        boolean keepRunning = true;
        while (keepRunning) {
            Scanner scanner = new Scanner(System.in);
            try {
                System.out.println("Admin Menu");
                System.out.println("------------------------------------------------------");
                System.out.println("1. See all Customers");
                System.out.println("2. See all Rooms");
                System.out.println("3. See all Reservations");
                System.out.println("4. Add a Room");
                System.out.println("5. Back to Main Menu");
                System.out.println("------------------------------------------------------");
                System.out.println("Please select a number for the menu option");
                int selection = Integer.parseInt(scanner.nextLine());
                if (selection == 1) {
                    Collection<Customer> allCustomers = AdminResource.getAllCustomers();
                    for (Customer customerInfo : allCustomers) {
                        System.out.println(customerInfo);
                    }
                    //First Name: Jeff Last Name: Phillips Email: j@gmail.com
                } else if (selection == 2) {
                    Collection<IRoom> allRooms = AdminResource.getAllRooms();
                    for (IRoom roomInfo : allRooms) {
                        System.out.println(roomInfo);
                    }
                    //Room Number: 100 Single bed Room Price: $135.0
                } else if (selection == 3) {
                    AdminResource.displayAllReservations();
                } else if (selection == 4) {
                    addRoomInput();
                } else if (selection == 5) {
                    return;
                } else {
                    System.out.println("Please enter a number between 1 and 5");
                }
            } catch (Exception ex) {
                System.out.println("\n Error - Invalid Input\n");
            }
        }
    }
    public final static void addRoomInput() {
        Scanner scanner = new Scanner(System.in);
        boolean keepRunning = true;
        boolean keepRunningAddAnother;
        int roomNumber;
        double pricePerNight;
        int roomTypeNumber;
        RoomType rType = RoomType.SINGLE;
        List<IRoom> rooms = new ArrayList<>();
        while (keepRunning) {
            try {
                System.out.println("Enter room number");
                roomNumber = Integer.parseInt(scanner.nextLine());
                System.out.println("Enter price per night");
                pricePerNight = Double.parseDouble(scanner.nextLine());
                roomTypeNumber = roomTypeInput();
                if (roomTypeNumber == 0) {
                    return;
                }
                else if (roomTypeNumber == 1) {
                    rType= RoomType.SINGLE;
                }
                else if (roomTypeNumber == 2) {
                    rType= RoomType.DOUBLE;
                }
                rooms.add(new Room(Integer.toString(roomNumber), pricePerNight, rType));
                keepRunningAddAnother = true;
                while (keepRunningAddAnother) {
                    try {
                        System.out.println("Would you like to add another room y/n?");
                        String answer = scanner.nextLine();
                        if (answer.equalsIgnoreCase("y")) {
                            keepRunningAddAnother=false;
                        } else if (answer.equalsIgnoreCase("n")) {
                            keepRunning=false;
                            keepRunningAddAnother=false;
                        } else {
                            System.out.println("\n Error - Please enter Y (Yes) or N (No) \n");
                        }
                    } catch (Exception ex) {
                        System.out.println("\n Error - Invalid Input\n");
                        System.out.println("\n Try Again\n");
                    }
                }
            } catch (Exception ex) {
                System.out.println("\n Error - Invalid Input\n");
                System.out.println("\n Try Again\n");
            }
        }
        AdminResource.addRoom(rooms);
    }

    public final static int roomTypeInput() {
        boolean keepRunning = true;
        int roomType = 0;
        while (keepRunning) {
            try {
                Scanner scannerRoomType = new Scanner(System.in);
                System.out.println("Enter room type: 1 for single bed, 2 for double bed, 0 exit without adding the rooms");
                roomType = Integer.parseInt(scannerRoomType.nextLine());
                if (roomType != 1 && roomType != 2 && roomType != 0) {
                    System.out.println("Room type invalid");
                    roomType = roomTypeInput();
                }
                keepRunning = false;
            } catch (Exception ex) {
                System.out.println("\n Error - Invalid Input\n");
            }
        }
        return roomType;
    }
}
