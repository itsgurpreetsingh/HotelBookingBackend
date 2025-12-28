package com.hotelBooking.roomService.service;

import com.hotelBooking.roomService.model.*;
import com.hotelBooking.roomService.repository.*;
import org.springframework.beans.factory.annotation.*;
import org.springframework.stereotype.*;

import java.util.*;
@Service
public class RoomAvailabilityService {
    @Autowired
    RoomRepository roomRepository;
    public List<Room> checkAvailability(Long hotelId,int guests) {
        return roomRepository.findByHotelIdAndCapacityGreaterThanEqual(hotelId,guests);
    }

//    For feign client
public boolean isRoomAvailable(Long hotelId, Long roomId, int guests) {
    Room room = roomRepository.findByIdAndHotelId(roomId, hotelId)
            .orElseThrow(() -> new RuntimeException("Room not found for this hotel"));

    // Calculate required number of rooms
    int requiredRooms = (int) Math.ceil((double) guests / room.getCapacity());

    // Check if enough rooms are available
    return room.getAvailableRooms() >= requiredRooms;
}

    // Reduce availability after booking
    public void reduceRoomAvailability(Long hotelId, Long roomId, int guests) {
        Room room = roomRepository.findByIdAndHotelId(roomId, hotelId)
                .orElseThrow(() -> new RuntimeException("Room not found for this hotel"));

        int requiredRooms = (int) Math.ceil((double) guests / room.getCapacity());

        if (room.getAvailableRooms() < requiredRooms) {
            throw new RuntimeException("Not enough rooms available");
        }

        room.setAvailableRooms(room.getAvailableRooms() - requiredRooms);
        roomRepository.save(room);
    }

    // Restore availability of old room
    public void increaseRoomAvailability(Long hotelId, Long roomId, int guests) {
        Room room = roomRepository.findByIdAndHotelId(roomId, hotelId)
                .orElseThrow(() -> new RuntimeException("Room not found for this hotel"));

        int requiredRooms = (int) Math.ceil((double) guests / room.getCapacity());
        room.setAvailableRooms(room.getAvailableRooms() + requiredRooms);
        roomRepository.save(room);
    }

}
