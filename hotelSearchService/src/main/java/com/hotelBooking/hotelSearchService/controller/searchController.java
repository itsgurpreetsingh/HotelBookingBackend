package com.hotelBooking.hotelSearchService.controller;

import com.hotelBooking.hotelSearchService.model.*;
import com.hotelBooking.hotelSearchService.service.*;
import org.springframework.beans.factory.annotation.*;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/search")
public class searchController {

    @Autowired
    searchService search;

    @GetMapping("/landmark/{landMark}")
    public List<Hotel> findByLandMark(@PathVariable String landMark){
        return search.searchHotelByLandmark(landMark);
    }

}
