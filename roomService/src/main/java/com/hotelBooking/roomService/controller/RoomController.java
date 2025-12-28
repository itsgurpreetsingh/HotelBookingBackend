package com.hotelBooking.roomService.controller;

import com.hotelBooking.roomService.model.*;
import com.hotelBooking.roomService.service.*;
import org.springframework.beans.factory.annotation.*;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/room")
public class RoomController {
    @Autowired
    RoomAvailabilityService availabilityCheck;

    @Autowired
    addRoomService add;

    @GetMapping("/Availability/{hotelId}/{guests}")
    public List<Room> findByHotelId(@PathVariable Long hotelId, @PathVariable int guests) {
        return  availabilityCheck.checkAvailability(hotelId,guests);
    }

    @PostMapping("/addRoom")
    public String addRoom(@RequestBody Room room) {
        return add.addRoom(room);
    }

//    For feign client
    @GetMapping("/check")
    public boolean checkRoomAvailability(
            @RequestParam Long hotelId,
            @RequestParam Long roomId,
            @RequestParam int guests) {

        return availabilityCheck.isRoomAvailable(hotelId, roomId, guests);
    }

    @PutMapping("/reduce")
    public void reduceAvailability(
            @RequestParam Long hotelId,
            @RequestParam Long roomId,
            @RequestParam int guests) {

        availabilityCheck.reduceRoomAvailability(hotelId, roomId,guests);
    }

    @PutMapping("/increase")
    public void increaseAvailability(
            @RequestParam Long hotelId,
            @RequestParam Long roomId,
            @RequestParam int guests) {

        availabilityCheck.increaseRoomAvailability(hotelId, roomId,guests);
    }

}
