import java.sql.*;
import java.util.Scanner;

public class FlightBookingSystem {
    // Database credentials - Update these as per your local setup
    private static final String URL = "jdbc:mysql://localhost:3306/airlinedb";
    private static final String USER = "root";
    private static final String PASSWORD = "password"; // Change this

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Accept details from user
        System.out.print("Enter Flight ID: ");
        int flightId = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        System.out.print("Enter Passenger Name: ");
        String passengerName = scanner.nextLine();

        System.out.print("Enter Number of Seats Requested: ");
        int seatsRequested = scanner.nextInt();

        Connection conn = null;
        try {
            // 1. Establish Connection
            conn = DriverManager.getConnection(URL, USER, PASSWORD);

            // 2. Set auto-commit to false
            conn.setAutoCommit(false);

            // 3. Check available seats and get price
            String checkQuery = "SELECT available_seats, price_per_seat FROM flights WHERE flight_id = ?";
            PreparedStatement pstmtCheck = conn.prepareStatement(checkQuery);
            pstmtCheck.setInt(1, flightId);
            ResultSet rs = pstmtCheck.executeQuery();

            if (rs.next()) {
                int availableSeats = rs.getInt("available_seats");
                double pricePerSeat = rs.getDouble("price_per_seat");

                if (availableSeats >= seatsRequested) {
                    // 4. If seats available -> deduct seats
                    String updateQuery = "UPDATE flights SET available_seats = available_seats - ? WHERE flight_id = ?";
                    PreparedStatement pstmtUpdate = conn.prepareStatement(updateQuery);
                    pstmtUpdate.setInt(1, seatsRequested);
                    pstmtUpdate.setInt(2, flightId);
                    pstmtUpdate.executeUpdate();

                    // 5. Insert into bookings
                    double totalAmount = seatsRequested * pricePerSeat;
                    String insertQuery = "INSERT INTO bookings (passenger_name, flight_id, seats_booked, total_amount) VALUES (?, ?, ?, ?)";
                    PreparedStatement pstmtInsert = conn.prepareStatement(insertQuery);
                    pstmtInsert.setString(1, passengerName);
                    pstmtInsert.setInt(2, flightId);
                    pstmtInsert.setInt(3, seatsRequested);
                    pstmtInsert.setDouble(4, totalAmount);
                    pstmtInsert.executeUpdate();

                    // 6. Commit
                    conn.commit();
                    System.out.println("Booking Successful!");
                    System.out.println("Total Amount: " + totalAmount);
                } else {
                    // 7. If seats insufficient -> rollback
                    conn.rollback();
                    System.out.println("Booking Failed: Not enough seats available");
                }
            } else {
                System.out.println("Booking Failed: Flight ID not found");
                conn.rollback();
            }

        } catch (SQLException e) {
            System.out.println("An error occurred during booking: " + e.getMessage());
            try {
                if (conn != null) {
                    conn.rollback();
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        } finally {
            try {
                if (conn != null) conn.close();
                if (scanner != null) scanner.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
