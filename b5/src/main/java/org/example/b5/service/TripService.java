package org.example.b5.service;

import lombok.RequiredArgsConstructor;
import org.example.b5.entity.Trip;
import org.example.b5.exception.NotFoundException;
import org.example.b5.repository.TripRepository;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
public class TripService {
    private final TripRepository tripRepository;
    public Trip findById(String id){
        return tripRepository.findById(id).orElseThrow(()->new NotFoundException("Trip not found"));
    }
    public List<Trip> findByFromLocationAndToLocation(String fromLocation, String toLocation){
        return tripRepository.findTripByFromLocationAndToLocation(fromLocation,toLocation);
    }
}
