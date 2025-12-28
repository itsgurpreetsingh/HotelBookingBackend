package com.hotelBooking.roomService.repository;

import com.hotelBooking.roomService.model.*;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.*;

import java.util.*;

public interface RoomRepository extends JpaRepository<Room, Long> {
    List<Room> findByHotelIdAndCapacityGreaterThanEqual(Long hotelId, int count);

    //For searching
    Optional<Room> findByIdAndHotelId(Long roomId, Long hotelId);

}
