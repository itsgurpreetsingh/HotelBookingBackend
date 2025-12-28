package com.hotelBooking.hotelSearchService.repository;

import com.hotelBooking.hotelSearchService.model.*;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.*;

import java.util.*;

public interface HotelRepository extends JpaRepository<Hotel, Long> {
    List<Hotel> findByLandmarkContainingIgnoreCase(String landmark);
}
