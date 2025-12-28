package com.hotelBooking.bookingService.controller;

import com.hotelBooking.bookingService.model.*;
import com.hotelBooking.bookingService.service.*;
import org.springframework.beans.factory.annotation.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/book")
public class BookingController {
    @Autowired
    private BookingService bookingService;

    @PostMapping("/bookroom")
    public String bookRoom(@RequestBody Booking booking){
        return bookingService.roomBooking(booking);
    }

    @PutMapping("/update/{bookId}")
    public String updateBooking(@PathVariable Long bookId, @RequestBody Booking updatedbooking){
       return bookingService.updateBooking(bookId,updatedbooking);
    }
}
