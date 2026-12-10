package com.example.hotel.repository;

import com.example.hotel.model.Booking;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class BookingRepository {

    private final List<Booking> bookings = new ArrayList<>();
    private Long nextId = 1L;

    public List<Booking> findAll() {
        return bookings;
    }

    public Booking save(Booking booking) {
        booking.setId(nextId);
        nextId++;
        bookings.add(booking);
        return booking;
    }

    public boolean deleteById(Long id) {
        for (Booking booking : bookings) {
            if (booking.getId().equals(id)) {
                bookings.remove(booking);
                return true;
            }
        }
        return false;
    }

    public int countByRoomType(String roomType) {
        int count = 0;
        for (Booking booking : bookings) {
            if (booking.getRoomType().equals(roomType)) {
                count++;
            }
        }
        return count;
    }
}
