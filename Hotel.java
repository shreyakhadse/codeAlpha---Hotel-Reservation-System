import java.util.*;

public class Hotel {
    private ArrayList<Room> rooms;
    private ArrayList<Booking> bookings;

    public Hotel() {
        rooms = new ArrayList<>();
        bookings = new ArrayList<>();
        loadRooms();
    }

    private void loadRooms() {
        // 3 rooms per category for demo
        for (int i = 101; i <= 103; i++) {
            rooms.add(new Room(i, "Standard"));
        }
        for (int i = 201; i <= 203; i++) {
            rooms.add(new Room(i, "Deluxe"));
        }
        for (int i = 301; i <= 303; i++) {
            rooms.add(new Room(i, "Suite"));
        }
    }

    public void showAvailableRooms() {
        for (Room r : rooms) {
            if (r.isAvailable()) {
                System.out.println(r);
            }
        }
    }

    public Room findAvailableRoom(String category) {
        for (Room r : rooms) {
            if (r.getCategory().equalsIgnoreCase(category) && r.isAvailable()) {
                return r;
            }
        }
        return null;
    }

    public boolean makeBooking(String name, String category) {
        Room room = findAvailableRoom(category);
        if (room == null) {
            System.out.println("No available rooms in " + category);
            return false;
        }
        room.bookRoom();
        Booking booking = new Booking(name, room.getRoomNumber(), category);
        bookings.add(booking);
        System.out.println("Payment simulated for " + name + ". Booking successful!");
        return true;
    }

    public boolean cancelBooking(String name) {
        Iterator<Booking> iterator = bookings.iterator();
        while (iterator.hasNext()) {
            Booking b = iterator.next();
            if (b.getCustomerName().equalsIgnoreCase(name)) {
                for (Room r : rooms) {
                    if (r.getRoomNumber() == b.getRoomNumber()) {
                        r.cancelBooking();
                        break;
                    }
                }
                iterator.remove();
                System.out.println("Booking cancelled for " + name);
                return true;
            }
        }
        System.out.println("No booking found for " + name);
        return false;
    }

    public void showAllBookings() {
        if (bookings.isEmpty()) {
            System.out.println("No bookings found.");
            return;
        }
        for (Booking b : bookings) {
            System.out.println(b);
        }
    }
}
