package com.example.BookingsApi.Service;

import com.example.BookingsApi.Model.Booking;
import com.example.BookingsApi.Repository.BookingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookingService {
    private final BookingRepository bookingRepository;


    public String createBooking(Booking booking) {
        List<Booking> conflicts = bookingRepository.findByRoomIdAndCheckInLessThanAndCheckOutGreaterThan(
                booking.getRoomId(),
                booking.getCheckOut(),
                booking.getCheckIn()
        );
        if (!conflicts.isEmpty()) {
            return " Room is already booked during this time!";
        }
        booking.setStatus("Booked");
        bookingRepository.save(booking);
        return "Booked successfully!";

    }

    public String cancelBooking(Long id) {
        Booking booking = bookingRepository.findById(id).orElse(null);
        if (booking != null) {
            booking.setStatus("cancelled");
            bookingRepository.save(booking);
            return "Booking cancelled successfully";
        }
        return "booking not found";
    }

    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }
}

