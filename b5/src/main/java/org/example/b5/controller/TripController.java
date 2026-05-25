package org.example.b5.controller;

import lombok.RequiredArgsConstructor;
import org.example.b5.entity.Trip;
import org.example.b5.exception.NotFoundException;
import org.example.b5.service.TripService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/trips")
@RequiredArgsConstructor
public class TripController {
    private final TripService tripService;
    @GetMapping("/{id}")
    public ResponseEntity<Trip> getTripById(@PathVariable String id) {
        try{
            return ResponseEntity.ok(tripService.findById(id));
        }catch(NotFoundException e){
            return ResponseEntity.notFound().build();
        }
    }
    @GetMapping
    public ResponseEntity<List<Trip>> getTripByLocation(@RequestParam(name = "from",defaultValue = "") String from, @RequestParam(name = "to",defaultValue = "") String to) {
        return ResponseEntity.ok(tripService.findByFromLocationAndToLocation(from,to));
    }
}
