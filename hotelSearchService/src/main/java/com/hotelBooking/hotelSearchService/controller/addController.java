package com.hotelBooking.hotelSearchService.controller;

import com.hotelBooking.hotelSearchService.model.*;
import com.hotelBooking.hotelSearchService.service.*;
import org.springframework.beans.factory.annotation.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/hotel")
public class addController {
    @Autowired
    addHotelService addService;

    @PostMapping("/add")
    String addHotel(@RequestBody Hotel h){
        return addService.addHotels(h);
    }
}
