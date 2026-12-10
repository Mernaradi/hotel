package com.example.hotel.service;

import com.example.hotel.exception.BookingNotFoundException;
import com.example.hotel.exception.GuestCapacityException;
import com.example.hotel.exception.RoomFullyBookedException;
import com.example.hotel.model.Booking;
import com.example.hotel.model.RoomType;
import com.example.hotel.repository.BookingRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;

    public BookingService(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }

    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    public Booking createBooking(Booking booking) {
        RoomType roomType = RoomType.fromDisplayName(booking.getRoomType());

        if (booking.getNumberOfGuests() > roomType.getMaxGuests()) {
            throw new GuestCapacityException(
                    roomType.getDisplayName() + " har plats för max " + roomType.getMaxGuests() + " gäster");
        }

        if (getAvailableRooms(roomType) <= 0) {
            throw new RoomFullyBookedException(
                    "Alla rum av typen " + roomType.getDisplayName() + " är fullbokade");
        }

        booking.setTotalPrice(roomType.getPrice());
        return bookingRepository.save(booking);
    }

    public void deleteBooking(Long id) {
        boolean deleted = bookingRepository.deleteById(id);
        if (!deleted) {
            throw new BookingNotFoundException("Ingen bokning med id " + id);
        }
    }

    public int getAvailableRooms(RoomType roomType) {
        return roomType.getTotalRooms() - bookingRepository.countByRoomType(roomType.getDisplayName());
    }

    public List<Map<String, Object>> getRooms() {
        List<Map<String, Object>> rooms = new ArrayList<>();
        for (RoomType type : RoomType.values()) {
            Map<String, Object> room = new LinkedHashMap<>();
            room.put("roomType", type.getDisplayName());
            room.put("price", type.getPrice());
            room.put("maxGuests", type.getMaxGuests());
            room.put("availableRooms", getAvailableRooms(type));
            rooms.add(room);
        }
        return rooms;
    }
}