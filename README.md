# Bookings API

The Bookings API is a Spring Boot application that manages rooms and bookings.
It prevents double-bookings, allows booking cancellations, and helps organizations manage room availability easily.

---

## Key Features

***Room Management:***

- Add new rooms with name, capacity, and location

- View all available rooms

- Delete rooms

***Booking Management:***

- Create bookings with check-in/check-out time

- Automatically checks for booking conflicts

- Cancel existing bookings

View all bookings

---

## Tech Stack

- Java 17

- Spring Boot

- Hibernate/JPA

- MySQL / H2 (configurable)

- Maven

- Lombok

- Postman

---

## Project Structure

***controllers/ – Handles HTTP requests***

- BookingController.java, RoomController.java

***services/ – Business logic***

- BookingService.java, RoomService.java

***models/ – Database entities***

- Booking.java, Room.java

***repository/ – Database access layer***

- BookingRepository.java, RoomRepository.java

---

## API Endpoints Overview

***Rooms***

- POST /rooms – Add a new room

- GET /rooms – Get all rooms

- DELETE /rooms/{id} – Delete a room

***Bookings***

- POST /bookings – Create a booking (prevents double bookings)

- GET /bookings – Get all bookings

- DELETE /bookings/{id} – Cancel a booking

---

## Example Flow

1. Admin/HR adds rooms (e.g., "Conference Room A")

2. Employees create bookings with check-in/check-out times

3. System prevents conflicts and confirms bookings

4. Users can cancel or view all bookings anytime

---

## Sample JSON

***Add Room***

{
  "name": "Conference Hall A",
  "capacity": 20,
  "location": "2nd Floor"
}


***Create Booking***

{
  "roomId": 1,
  "checkIn": "2025-09-10T10:00:00",
  "checkOut": "2025-09-10T12:00:00",
  "status": ""
}
