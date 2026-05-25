package org.example.b5.repository;

import org.example.b5.entity.Booking;
import org.example.b5.entity.Trip;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface TripRepository extends JpaRepository<Trip,String> {
    @Query("select t from Trip t where t.status=true and t.fromLocation like %:from% and t.toLocation like %:to%")
    List<Trip> findTripByFromLocationAndToLocation(@Param("from") String fromLocation, @Param("to") String toLocation);
}
