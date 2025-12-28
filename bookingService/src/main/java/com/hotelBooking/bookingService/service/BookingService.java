package com.hotelBooking.bookingService.service;

import com.hotelBooking.bookingService.client.*;
import com.hotelBooking.bookingService.model.*;
import com.hotelBooking.bookingService.repository.*;
import org.springframework.beans.factory.annotation.*;
import org.springframework.stereotype.*;

import java.awt.print.*;

@Service
public class BookingService {
    @Autowired
    bookingRepository BookingRepository;

    @Autowired
    private RoomClient roomClient;

    public String roomBooking(Booking booking) {
        boolean available = roomClient.isRoomAvailable(
                booking.getHotelId(),
                booking.getRoomId(),
                booking.getNumberOfGuests()
        );

        if (!available) {
            return "Room not available";
        }

        roomClient.reduceRoomAvailability(
                booking.getHotelId(),
                booking.getRoomId(),
                booking.getNumberOfGuests()
        );

        booking.setStatus("CONFIRMED");
        BookingRepository.save(booking);

        return "Room Booked Successfully! with booking id: " + booking.getId();
    }

    public String updateBooking(Long bookId, Booking updateBooking) {

        // Find existing booking
        Booking existingBooking = BookingRepository.findById(bookId)
                .orElseThrow(() -> new RuntimeException("Booking not found with id: " + bookId));

        boolean hotelChanged = !existingBooking.getHotelId().equals(updateBooking.getHotelId());
        boolean roomChanged = !existingBooking.getRoomId().equals(updateBooking.getRoomId());
        boolean guestsChanged = existingBooking.getNumberOfGuests() != updateBooking.getNumberOfGuests();

        // Case 1: Hotel is same, but room is different
        if (!hotelChanged && roomChanged) {
            // Check availability in the new room
            boolean available = roomClient.isRoomAvailable(
                    existingBooking.getHotelId(),
                    updateBooking.getRoomId(),
                    updateBooking.getNumberOfGuests()
            );
            if (!available) {
                return "Rooms not available in the selected room!";
            }

            // Reduce new room availability
            roomClient.reduceRoomAvailability(
                    existingBooking.getHotelId(),
                    updateBooking.getRoomId(),
                    updateBooking.getNumberOfGuests()
            );

            // Restore old room availability
            roomClient.increaseRoomAvailability(
                    existingBooking.getHotelId(),
                    existingBooking.getRoomId(),
                    existingBooking.getNumberOfGuests()
            );
        }
        // Case 2: Hotel and room are same, but number of guests changed
        else if (!hotelChanged && !roomChanged && guestsChanged) {
            int oldGuests = existingBooking.getNumberOfGuests();
            int newGuests = updateBooking.getNumberOfGuests();

            if (newGuests > oldGuests) {
                int additionalGuests = newGuests - oldGuests;

                boolean available = roomClient.isRoomAvailable(
                        existingBooking.getHotelId(),
                        existingBooking.getRoomId(),
                        additionalGuests
                );
                if (!available) {
                    return "Not enough rooms for the increased number of guests!";
                }

                roomClient.reduceRoomAvailability(
                        existingBooking.getHotelId(),
                        existingBooking.getRoomId(),
                        additionalGuests
                );
            } else if (newGuests < oldGuests) {
                int reducedGuests = oldGuests - newGuests;
                roomClient.increaseRoomAvailability(
                        existingBooking.getHotelId(),
                        existingBooking.getRoomId(),
                        reducedGuests
                );
            }
        }
        //  Case 3: Hotel is different (room may also be different)
        else if (hotelChanged) {
            // Check availability in new hotel & room
            boolean available = roomClient.isRoomAvailable(
                    updateBooking.getHotelId(),
                    updateBooking.getRoomId(),
                    updateBooking.getNumberOfGuests()
            );
            if (!available) {
                return "Rooms not available in the selected hotel/room!";
            }

            // Reduce availability in new hotel & room
            roomClient.reduceRoomAvailability(
                    updateBooking.getHotelId(),
                    updateBooking.getRoomId(),
                    updateBooking.getNumberOfGuests()
            );

            // Restore availability in old hotel & room
            roomClient.increaseRoomAvailability(
                    existingBooking.getHotelId(),
                    existingBooking.getRoomId(),
                    existingBooking.getNumberOfGuests()
            );
        }

        // 5️⃣ Update booking details
        existingBooking.setHotelId(updateBooking.getHotelId());
        existingBooking.setRoomId(updateBooking.getRoomId());
        existingBooking.setNumberOfGuests(updateBooking.getNumberOfGuests());
        existingBooking.setCheckInDate(updateBooking.getCheckInDate());
        existingBooking.setCheckOutDate(updateBooking.getCheckOutDate());
        existingBooking.setStatus("CONFIRMED");

        // 6️⃣ Save updated booking
        BookingRepository.save(existingBooking);

        return "Booking Updated Successfully!";
    }




}
