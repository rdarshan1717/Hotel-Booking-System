import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;

public class HotelBookingSystem {
    private static final int NUM_ROOMS = 10; 
    private static boolean[] roomsAvailable = new boolean[NUM_ROOMS];  
    private static String[] guestNames = new String[NUM_ROOMS]; 
    private static LocalDate[] arrivalDates = new LocalDate[NUM_ROOMS];
    private static LocalDate[] departureDates = new LocalDate[NUM_ROOMS]; 
    private static Scanner scanner = new Scanner(System.in);  
    
    public static void main(String[] args) {
        for (int i = 0; i < NUM_ROOMS; i++) {
            roomsAvailable[i] = true; 
            guestNames[i] = ""; 
        }
        while (true) {
            System.out.println("Welcome to the hotel booking system!");
            System.out.println("1. Book a room");
            System.out.println("2. Cancel booking");
            System.out.println("3. Check room availability");
            System.out.println("4. View all bookings");
            System.out.println("5. Exit");
            System.out.print("Enter your choice (1-5): ");
            int choice = scanner.nextInt();
            switch (choice) {
                case 1:
                    bookRoom();
                    break;
                case 2:
                    cancelBooking();
                    break;
                case 3:
                    checkRoomAvailability();
                    break;
                case 4:
                    viewAllBookings();
                    break;
                case 5:
                    System.out.println("Thank you for using the hotel booking system. Goodbye!");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice. Please try again.");
                    break;
            }
        }
    }
    
    private static void checkRoomAvailability() {
        System.out.println("Room availability:");
        for (int i = 0; i < NUM_ROOMS; i++) {
            System.out.println("Room " + (i+1) + ": " + (roomsAvailable[i] ? "Available" : "Occupied"));
        }
    }
    
    private static void bookRoom() {
        System.out.print("Enter the room number you want to book (1-" + NUM_ROOMS + "): ");
        int roomNumber = scanner.nextInt();
        if (roomNumber < 1 || roomNumber > NUM_ROOMS) {
            System.out.println("Invalid room number. Please try again.");
            return;
        }
        if (!roomsAvailable[roomNumber-1]) {
            System.out.println("Sorry, room " + roomNumber + " is already occupied.");
            return;
        }
        System.out.print("Enter guest name: ");
        String guestName = scanner.next();
        System.out.print("Enter arrival date (YYYY-MM-DD): ");
        LocalDate arrivalDate = LocalDate.parse(scanner.next(), DateTimeFormatter.ISO_LOCAL_DATE);
        System.out.print("Enter departure date (YYYY-MM-DD): ");
        LocalDate departureDate = LocalDate.parse(scanner.next(), DateTimeFormatter.ISO_LOCAL_DATE);
        if (arrivalDate.isAfter(departureDate)) {
            System.out.println("Invalid dates. Departure date must be after arrival date. Please try again.");
            return;
        }
        int numDays = (int) ChronoUnit.DAYS.between(arrivalDate, departureDate);
        double roomCost = numDays * getRoomRate(roomNumber);
        System.out.println("Total cost for room " + roomNumber + " for " + numDays + " days is: $" + roomCost);
        System.out.print("Confirm booking? (Y/N): ");
        String confirm = scanner.next();
        if (confirm.equalsIgnoreCase("Y")) {
            roomsAvailable[roomNumber-1] = false;
            guestNames[roomNumber-1] = guestName;
            arrivalDates[roomNumber-1] = arrivalDate;
            departureDates[roomNumber-1] = departureDate;
            System.out.println("Room " + roomNumber + " booked for " + guestName + ".");
        } else {
            System.out.println("Booking cancelled.");
        }
    }

    private static void cancelBooking() {     
        System.out.print("Enter the room number you want to cancel (1-" + NUM_ROOMS + "): ");
        int roomNumber = scanner.nextInt();
        if (roomNumber < 1 || roomNumber > NUM_ROOMS) {
            System.out.println("Invalid room number. Please try again.");
            return;
        }
        if (roomsAvailable[roomNumber-1]) {
            System.out.println("Room " + roomNumber + " is not currently booked.");
            return;
        }
        roomsAvailable[roomNumber-1] = true;
        guestNames[roomNumber-1] = "";
        arrivalDates[roomNumber-1] = null;
        departureDates[roomNumber-1] = null;
        System.out.println("Booking for room " + roomNumber + " cancelled.");
    }

    private static void viewAllBookings() {
        System.out.println("Current bookings:");
        boolean allRoomsAvailable = true;
        for (int i = 0; i < NUM_ROOMS; i++) {
            if (!roomsAvailable[i]) {
                System.out.println("Room " + (i+1) + ": " + guestNames[i] + ", Arrival Date: " + arrivalDates[i] + ", Departure Date: " + departureDates[i]);
                allRoomsAvailable = false;
            }
        }
        if (allRoomsAvailable) {
            System.out.println("No rooms are currently booked.");
        }
    }
    
    private static double getRoomRate(int roomNumber) {
        switch (roomNumber) {
            case 1:
                return 100.0;
            case 2:
                return 120.0;
            case 3:
                return 140.0;
            case 4:
                return 160.0;
            case 5:
                return 180.0;
            case 6:
                return 200.0;
            case 7:
                return 220.0;
            case 8:
                return 240.0;
            case 9:
                return 260.0;
            case 10:
                return 280.0;
            default:
                return 0.0;
        }
    }   
}