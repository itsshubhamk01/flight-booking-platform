-- Sample flight data for testing
INSERT INTO flights (flight_number, airline, origin, destination, departure_time, arrival_time, total_seats, available_seats, price, aircraft_type, status) VALUES
('AA101', 'American Airlines', 'New York', 'Los Angeles', '2024-12-20 08:00:00', '2024-12-20 11:30:00', 180, 150, 299.99, 'Boeing 737', 'AVAILABLE'),
('UA202', 'United Airlines', 'Chicago', 'Miami', '2024-12-20 10:15:00', '2024-12-20 13:45:00', 200, 180, 349.99, 'Airbus A320', 'AVAILABLE'),
('DL303', 'Delta Airlines', 'New York', 'San Francisco', '2024-12-20 14:00:00', '2024-12-20 17:30:00', 220, 200, 399.99, 'Boeing 787', 'AVAILABLE'),
('SW404', 'Southwest Airlines', 'Dallas', 'Las Vegas', '2024-12-20 09:30:00', '2024-12-20 11:00:00', 175, 160, 199.99, 'Boeing 737', 'AVAILABLE'),
('JB505', 'JetBlue', 'Boston', 'Orlando', '2024-12-20 12:00:00', '2024-12-20 15:00:00', 190, 175, 279.99, 'Airbus A321', 'AVAILABLE');

