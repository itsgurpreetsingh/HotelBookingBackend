package com.hotelBooking.hotelSearchService.service;

import com.hotelBooking.hotelSearchService.model.*;
import com.hotelBooking.hotelSearchService.repository.*;
import org.springframework.beans.factory.annotation.*;
import org.springframework.stereotype.*;

import java.util.*;

@Service
public class searchService {
    @Autowired
    HotelRepository hotelRepository;
    private List<Hotel> hotelList;
    public List<Hotel> searchHotelByLandmark(String landMark){
        List<Hotel> hotelList = new ArrayList<>();
        hotelList=hotelRepository.findByLandmarkContainingIgnoreCase(landMark);
        return hotelList;
    }
}
