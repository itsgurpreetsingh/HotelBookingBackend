package com.hotelBooking.bookingService.repository;

import com.hotelBooking.bookingService.model.*;
import org.springframework.data.jpa.repository.*;

public interface bookingRepository extends JpaRepository<Booking,Long> {

}
