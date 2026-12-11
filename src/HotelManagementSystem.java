
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class HotelManagementSystem {

    private static final String URL = "jdbc:mysql://localhost:3306/hotel_db";
    private static final String USER = "root";
    private static final String PASSWORD = System.getenv("DB_PASSWORD");

    ;

    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in); Connection con = DriverManager.getConnection(URL, USER, PASSWORD)) {

            System.out.println("Database Connected Successfully!");

            int choice;

            do {
                System.out.println("\n===== HOTEL MANAGEMENT SYSTEM =====\n");
                System.out.println("1. Add Booking");
                System.out.println("2. View All Bookings");
                System.out.println("3. Search Booking");
                System.out.println("4. Update Booking");
                System.out.println("5. Delete Booking");
                System.out.println("6. Exit");
                System.out.print("\nEnter your choice: ");

                choice = readInt(sc);

                switch (choice) {
                    case 1 ->
                        addBooking(con, sc);
                    case 2 ->
                        viewBookings(con);
                    case 3 ->
                        searchBooking(con, sc);
                    case 4 ->
                        updateBooking(con, sc);
                    case 5 ->
                        deleteBooking(con, sc);
                    case 6 ->
                        System.out.println("Thank you for using Hotel Management System!");
                    default ->
                        System.out.println("Invalid Choice! Please enter a number from 1 to 6.");
                }

            } while (choice != 6);

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }

    // Reads a whole number; returns -1 if the user types something invalid
    private static int readInt(Scanner sc) {
        try {
            return sc.nextInt();
        } catch (InputMismatchException e) {
            return -1;
        } finally {
            sc.nextLine(); // clear the rest of the line
        }
    }

    // Reads a decimal number; returns -1 if the user types something invalid
    private static double readDouble(Scanner sc) {
        try {
            return sc.nextDouble();
        } catch (InputMismatchException e) {
            return -1;
        } finally {
            sc.nextLine();
        }
    }

    // 1. Add Booking
    private static void addBooking(Connection con, Scanner sc) throws SQLException {

        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Room Number: ");
        int roomNumber = readInt(sc);

        System.out.print("Enter Room Type: ");
        String roomType = sc.nextLine();

        System.out.print("Enter Number of Days: ");
        int days = readInt(sc);

        System.out.print("Enter Total Amount: ");
        double amount = readDouble(sc);

        if (roomNumber < 0 || days < 0 || amount < 0) {
            System.out.println("Invalid number entered! Booking not added.");
            return;
        }

        String sql = "INSERT INTO bookings "
                + "(customer_name, room_number, room_type, number_of_days, total_amount) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, name);
            ps.setInt(2, roomNumber);
            ps.setString(3, roomType);
            ps.setInt(4, days);
            ps.setDouble(5, amount);

            if (ps.executeUpdate() > 0) {
                System.out.println("Booking Added Successfully!");
            } else {
                System.out.println("Failed to add booking.");
            }
        }
    }

    // 2. View All Bookings
    private static void viewBookings(Connection con) throws SQLException {

        String sql = "SELECT * FROM bookings";

        try (PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            boolean found = false;

            while (rs.next()) {
                found = true;
                displayBooking(rs);
            }

            if (!found) {
                System.out.println("No Bookings Found!");
            }
        }
    }

    // 3. Search Booking
    private static void searchBooking(Connection con, Scanner sc) throws SQLException {

        System.out.print("Enter Booking ID: ");
        int id = readInt(sc);

        String sql = "SELECT * FROM bookings WHERE booking_id = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    displayBooking(rs);
                } else {
                    System.out.println("Booking Not Found!");
                }
            }
        }
    }

    // 4. Update Booking
    private static void updateBooking(Connection con, Scanner sc) throws SQLException {

        System.out.print("Enter Booking ID to Update: ");
        int id = readInt(sc);

        System.out.print("Enter New Customer Name: ");
        String name = sc.nextLine();

        System.out.print("Enter New Room Number: ");
        int roomNumber = readInt(sc);

        System.out.print("Enter New Room Type: ");
        String roomType = sc.nextLine();

        System.out.print("Enter New Number of Days: ");
        int days = readInt(sc);

        System.out.print("Enter New Total Amount: ");
        double amount = readDouble(sc);

        if (roomNumber < 0 || days < 0 || amount < 0) {
            System.out.println("Invalid number entered! Booking not updated.");
            return;
        }

        String sql = "UPDATE bookings SET customer_name = ?, room_number = ?, "
                + "room_type = ?, number_of_days = ?, total_amount = ? "
                + "WHERE booking_id = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, name);
            ps.setInt(2, roomNumber);
            ps.setString(3, roomType);
            ps.setInt(4, days);
            ps.setDouble(5, amount);
            ps.setInt(6, id);

            if (ps.executeUpdate() > 0) {
                System.out.println("Booking Updated Successfully!");
            } else {
                System.out.println("Booking Not Found!");
            }
        }
    }

    // 5. Delete Booking
    private static void deleteBooking(Connection con, Scanner sc) throws SQLException {

        System.out.print("Enter Booking ID to Delete: ");
        int id = readInt(sc);

        String sql = "DELETE FROM bookings WHERE booking_id = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);

            if (ps.executeUpdate() > 0) {
                System.out.println("Booking Deleted Successfully!");
            } else {
                System.out.println("Booking Not Found!");
            }
        }
    }

    private static void displayBooking(ResultSet rs) throws SQLException {
        System.out.println("\n----- BOOKING DETAILS -----");
        System.out.println("Booking ID     : " + rs.getInt("booking_id"));
        System.out.println("Customer Name  : " + rs.getString("customer_name"));
        System.out.println("Room Number    : " + rs.getInt("room_number"));
        System.out.println("Room Type      : " + rs.getString("room_type"));
        System.out.println("Number of Days : " + rs.getInt("number_of_days"));
        System.out.println("Total Amount   : " + rs.getDouble("total_amount"));
    }
}
