import java.util.Scanner;

public class HotelReservationSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Hotel hotel = new Hotel();
        boolean exit = false;

        while (!exit) {
            System.out.println("\n=== Hotel Booking System ===");
            System.out.println("1. View Available Rooms");
            System.out.println("2. Make a Booking");
            System.out.println("3. Cancel Booking");
            System.out.println("4. View All Bookings");
            System.out.println("5. Exit");
            System.out.print("Choose option: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    hotel.showAvailableRooms();
                    break;
                case 2:
                    System.out.print("Enter your name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter room category (Standard/Deluxe/Suite): ");
                    String category = scanner.nextLine();
                    hotel.makeBooking(name, category);
                    break;
                case 3:
                    System.out.print("Enter your name to cancel booking: ");
                    String cancelName = scanner.nextLine();
                    hotel.cancelBooking(cancelName);
                    break;
                case 4:
                    hotel.showAllBookings();
                    break;
                case 5:
                    exit = true;
                    System.out.println("Thank you for using the Hotel Booking System!");
                    break;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }

        scanner.close();
    }
}
