-- Database Setup for Flight Ticket Booking Program
CREATE DATABASE IF NOT EXISTS airlinedb;
USE airlinedb;

-- Create flights table
CREATE TABLE IF NOT EXISTS flights (
    flight_id INT PRIMARY KEY,
    flight_name VARCHAR(100) NOT NULL,
    available_seats INT NOT NULL,
    price_per_seat DECIMAL(10, 2) NOT NULL
);

-- Create bookings table
CREATE TABLE IF NOT EXISTS bookings (
    booking_id INT AUTO_INCREMENT PRIMARY KEY,
    passenger_name VARCHAR(100) NOT NULL,
    flight_id INT,
    seats_booked INT NOT NULL,
    total_amount DECIMAL(10, 2) NOT NULL,
    FOREIGN KEY (flight_id) REFERENCES flights(flight_id)
);

-- Insert sample data
INSERT INTO flights (flight_id, flight_name, available_seats, price_per_seat) VALUES
(101, 'IndiGo 6E-534', 10, 4500.00),
(102, 'Air India AI-101', 5, 5500.00),
(103, 'SpiceJet SG-202', 0, 3200.00);
