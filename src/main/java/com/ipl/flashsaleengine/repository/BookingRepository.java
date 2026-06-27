package com.ipl.flashsaleengine.repository;

import com.ipl.flashsaleengine.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepository extends JpaRepository<Booking,Long> {

}