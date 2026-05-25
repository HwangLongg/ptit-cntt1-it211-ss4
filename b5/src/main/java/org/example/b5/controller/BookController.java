package org.example.b5.controller;

import lombok.RequiredArgsConstructor;
import org.example.b5.entity.Booking;
import org.example.b5.exception.NotFoundException;
import org.example.b5.service.BookingService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/bookings")
@RequiredArgsConstructor
public class BookController {
    private final BookingService bookingService;
    @PostMapping
    public ResponseEntity<Booking> createBooking(@RequestBody Booking booking) {
        booking.setStatus(true);
        return ResponseEntity.status(HttpStatus.CREATED).body(bookingService.save(booking));
    }
    @PatchMapping("/{id}")
    public ResponseEntity<Booking> cancelBooking(@PathVariable String id) {
        return cancelBookingById(id);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Booking> deleteBooking(@PathVariable String id) {
        return cancelBookingById(id);
    }
    @PutMapping("/{id}")
    public ResponseEntity<Booking> updateBooking(@PathVariable String id, @RequestBody Booking booking) {
        try {
            Booking booking1=bookingService.findBookingById(id);
            booking1.setUserName(booking.getUserName());
            booking1.setPhoneNumber(booking.getPhoneNumber());
            return ResponseEntity.ok(bookingService.save(booking1));
        }catch (NotFoundException e){
            return ResponseEntity.notFound().build();
        }
    }

    private ResponseEntity<Booking> cancelBookingById(String id) {
        try {
            Booking booking = bookingService.findBookingById(id);
            booking.setStatus(false);
            return ResponseEntity.ok(bookingService.save(booking));
        } catch (NotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
