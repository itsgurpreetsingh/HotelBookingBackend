package com.hotelBooking.bookingService.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "roomService")
public interface RoomClient {

    /**
     * Check if a room is available for a given hotel and guest count
     */
    @GetMapping("/room/check")
    boolean isRoomAvailable(
            @RequestParam("hotelId") Long hotelId,
            @RequestParam("roomId") Long roomId,
            @RequestParam("guests") int guests
    );

    /**
     * Reduce room availability after successful booking
     */
    @PutMapping("/room/reduce")
    void reduceRoomAvailability(
            @RequestParam("hotelId") Long hotelId,
            @RequestParam("roomId") Long roomId,
            @RequestParam("guests") int guests
    );

    @PutMapping("/room/increase")
    void increaseRoomAvailability(
            @RequestParam("hotelId") Long hotelId,
            @RequestParam("roomId") Long roomId,
            @RequestParam("guests") int guests
    );

}
