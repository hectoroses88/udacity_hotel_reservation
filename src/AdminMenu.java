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
                    System.out.println("TODO Add see all customers method");
                    //First Name: Jeff Last Name: Phillips Email: j@gmail.com
                    keepRunning = false;
                } else if (selection == 2) {
                    System.out.println("TODO Add see all rooms method");
                    //Room Number: 100 Single bed Room Price: $135.0
                    keepRunning = false;
                } else if (selection == 3) {
                    keepRunning = false;
                    System.out.println("TODO Add see all reservations method");
                } else if (selection == 4) {
                    addRoomInput();
                    keepRunning = false;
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
        boolean keepRunning2 = true;
        while (keepRunning) {
            try {
                System.out.println("Enter room number");
                int roomNumber = Integer.parseInt(scanner.nextLine());
                System.out.println("Enter price per night");
                int pricePerNight = Integer.parseInt(scanner.nextLine());
                int roomTypeNumber = roomTypeInput();
                if (roomTypeNumber == 0) {
                    return;
                } else {
                    //TODO if 1 then roomType class specific variable
                    System.out.println("TODO Add a Room method");
                }
                while (keepRunning2) {
                    try {
                        System.out.println("Would you like to add another room y/n?");
                        String answer = scanner.nextLine();
                        if (answer.equalsIgnoreCase("y")) {
                            addRoomInput();
                            keepRunning2=false;
                        } else if (answer.equalsIgnoreCase("n")) {
                            keepRunning2=false;
                        } else {
                            System.out.println("\n Error - Please enter Y (Yes) or N (No) \n");
                        }
                    } catch (Exception ex) {
                        System.out.println("\n Error - Invalid Input\n");
                    }
                }
                keepRunning = false;
            } catch (Exception ex) {
                System.out.println("\n Error - Invalid Input\n");
            }
        }
    }

    public final static int roomTypeInput() {
        boolean keepRunning = true;
        int roomType = 0;
        while (keepRunning) {
            try {
                Scanner scannerRoomType = new Scanner(System.in);
                System.out.println("Enter room type: 1 for single bed, 2 for double bed, 0 exit");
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
