package com.hotelBooking.roomService.service;

import com.hotelBooking.roomService.model.*;
import com.hotelBooking.roomService.repository.*;
import org.springframework.beans.factory.annotation.*;
import org.springframework.stereotype.*;
import org.springframework.web.bind.annotation.*;

@Service
public class addRoomService {
    @Autowired
    RoomRepository roomRepository;
    public String addRoom(Room room) {
        roomRepository.save(room);
        return "Room added successfully";
    }
}
