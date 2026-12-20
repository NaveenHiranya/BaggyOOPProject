-- Minimal demo seed data for a freshly created BaggageMS database.
-- Run Created_tables.sql first, then add registeredAt with:
-- src/main/resources/db/migrations/add_baggage_registered_at.sql
-- Run this file once after both steps.

USE baggagems;

INSERT INTO Person
    (personID, username, passwordHash, name, address, contactNo, accountStatus, role)
VALUES
    ('P001', 'admin1',     'Admin1234!',     'Demo Administrator', 'Colombo', '+94770000001', 'Active', 'Employee'),
    ('P002', 'checker1',   'Check1234!',     'Demo Checking Staff', 'Colombo', '+94770000002', 'Active', 'Employee'),
    ('P003', 'service1',   'Service1234!',   'Demo Customer Service', 'Colombo', '+94770000003', 'Active', 'Employee'),
    ('P004', 'handler1',   'Handle1234!',   'Demo Baggage Handler', 'Colombo', '+94770000004', 'Active', 'Employee'),
    ('P005', 'passenger1', 'Passenger1234!', 'Demo Passenger', 'Kandy', '+94770000005', 'Active', 'Passenger');

INSERT INTO `Role` (roleID, roleName)
VALUES
    ('R001', 'Administrator'),
    ('R002', 'Checking Staff'),
    ('R003', 'Customer Service'),
    ('R004', 'Baggage Handler');

INSERT INTO Employee (employeeID, personID, roleID, shift)
VALUES
    ('E001', 'P001', 'R001', 'Day'),
    ('E002', 'P002', 'R002', 'Day'),
    ('E003', 'P003', 'R003', 'Evening'),
    ('E004', 'P004', 'R004', 'Night');

INSERT INTO Passenger (passengerID, personID, passportNumber, nationality)
VALUES ('PA001', 'P005', 'D1234567', 'Sri Lankan');

INSERT INTO Airport (airportID, airportCode, airportName, city, country)
VALUES
    ('AP001', 'CMB', 'Bandaranaike International Airport', 'Colombo', 'Sri Lanka'),
    ('AP002', 'DXB', 'Dubai International Airport', 'Dubai', 'United Arab Emirates'),
    ('AP003', 'LHR', 'Heathrow Airport', 'London', 'United Kingdom'),
    ('AP004', 'DOH', 'Hamad International Airport', 'Doha', 'Qatar'),
    ('AP005', 'SIN', 'Changi Airport', 'Singapore', 'Singapore');

INSERT INTO Airline (airlineID, airlineName, airlineCode)
VALUES
    ('AL001', 'SriLankan Airlines', 'UL'),
    ('AL002', 'Emirates', 'EK'),
    ('AL003', 'Qatar Airways', 'QR'),
    ('AL004', 'Singapore Airlines', 'SQ');

INSERT INTO Flight
    (flightID, flightNumber, airlineID, departureAirportID, arrivalAirportID,
     departureDate, departureTime, arrivalDate, arrivalTime)
VALUES
    ('F001', 'UL225', 'AL001', 'AP001', 'AP002', '2026-12-10', '20:00:00', '2026-12-11', '00:30:00'),
    ('F002', 'EK500', 'AL002', 'AP002', 'AP003', '2026-12-11', '03:00:00', '2026-12-11', '07:30:00'),
    ('F003', 'UL308', 'AL001', 'AP001', 'AP004', '2026-12-11', '19:00:00', '2026-12-11', '21:30:00'),
    ('F004', 'QR655', 'AL003', 'AP004', 'AP003', '2026-12-12', '02:00:00', '2026-12-12', '07:00:00'),
    ('F005', 'SQ469', 'AL004', 'AP001', 'AP005', '2026-12-13', '23:00:00', '2026-12-14', '06:30:00');

INSERT INTO PassengerFlight
    (passengerFlightID, passengerID, flightID, bookingReference, seatNumber, checkInStatus)
VALUES
    ('PF001', 'PA001', 'F001', 'DEMO1001', '18A', 'Checked In'),
    ('PF002', 'PA001', 'F002', 'DEMO1001', '22C', 'Confirmed'),
    ('PF003', 'PA001', 'F003', 'DEMO1002', '14B', 'Confirmed'),
    ('PF004', 'PA001', 'F005', 'DEMO1003', '21A', 'Confirmed');

INSERT INTO Location (locationID, locationCode, locationName, airportID)
VALUES
    ('L001', 'CMB-CI', 'CMB Check-in Counter', 'AP001'),
    ('L002', 'CMB-SC', 'CMB Security Area', 'AP001'),
    ('L003', 'CMB-SO', 'CMB Sorting Area', 'AP001'),
    ('L004', 'DXB-TR', 'DXB Transfer Area', 'AP002'),
    ('L005', 'LHR-B4', 'LHR Baggage Belt 4', 'AP003');

INSERT INTO Baggage
    (tagNumber, passengerID, weight, status, currentLocationID, registeredAt)
VALUES
    ('BG10001', 'PA001', 23.50, 'In Transit', 'L004', '2026-12-10 15:20:00'),
    ('BG10002', 'PA001', 18.20, 'Lost', 'L003', '2026-12-11 08:10:00'),
    ('BG10003', 'PA001', 21.30, 'Checked In', 'L001', '2026-12-13 16:45:00');

INSERT INTO BaggageFlight (baggageTagNumber, flightID, sequenceNumber)
VALUES
    ('BG10001', 'F001', 1),
    ('BG10001', 'F002', 2),
    ('BG10002', 'F003', 1),
    ('BG10003', 'F005', 1);

INSERT INTO TrackingRecord
    (trackingID, baggageTagNumber, updaterID, flightID, `timestamp`, status, locationID, remarks)
VALUES
    ('T001', 'BG10001', 'P002', 'F001', '2026-12-10 15:20:00', 'Checked In', 'L001', 'Baggage accepted at check-in'),
    ('T002', 'BG10001', 'P004', 'F001', '2026-12-10 17:30:00', 'Loaded', 'L003', 'Baggage loaded for flight'),
    ('T003', 'BG10001', 'P004', 'F002', '2026-12-11 04:30:00', 'In Transit', 'L004', 'Baggage transferred at Dubai'),
    ('T004', 'BG10002', 'P002', 'F003', '2026-12-11 17:00:00', 'Checked In', 'L001', 'Baggage accepted at check-in'),
    ('T005', 'BG10003', 'P002', 'F005', '2026-12-13 16:45:00', 'Checked In', 'L001', 'Baggage accepted at check-in'),
    ('T006', 'BG10002', 'P003', 'F003', '2026-12-12 08:10:00', 'Lost', 'L003', 'Bag not found at transfer sorting area');

INSERT INTO LostBaggageReport
    (reportID, tagNumber, passengerID, officerID, reason, status, reportDate, resolvedDate)
VALUES
    ('LR001', 'BG10002', 'PA001', 'E003', 'Baggage not received at destination', 'Open', '2026-12-14 09:15:00', NULL),
    ('LR002', 'BG10001', 'PA001', 'E001', 'Baggage delayed during transfer', 'In Progress', '2026-12-12 10:00:00', NULL);


INSERT INTO EmployeeAuthorization
(authorizedName, authorizationPassword)
VALUES
('Admin', 'Admin123');


-- Demo credentials (passwords are stored as plain values in the current application):
-- Administrator:   admin1 / Admin1234!
-- Checking Staff:  checker1 / Check1234!
-- Customer Service: service1 / Service1234!
-- Baggage Handler: handler1 / Handle1234!
-- Passenger:       passenger1 / Passenger1234!
