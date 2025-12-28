package com.hotelBooking.hotelSearchService.service;

import com.hotelBooking.hotelSearchService.model.*;
import com.hotelBooking.hotelSearchService.repository.*;
import org.springframework.beans.factory.annotation.*;
import org.springframework.stereotype.*;

@Service
public class addHotelService {
    @Autowired
    HotelRepository hotelRepository;
    public String addHotels(Hotel h){
        hotelRepository.save(h);
        return "Hotel Added Successfully";
    }
}
