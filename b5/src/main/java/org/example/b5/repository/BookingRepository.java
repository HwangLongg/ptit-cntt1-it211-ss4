package org.example.b5.repository;

import org.example.b5.entity.Booking;
import org.example.b5.entity.Trip;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepository extends JpaRepository<Booking,String> {
}
