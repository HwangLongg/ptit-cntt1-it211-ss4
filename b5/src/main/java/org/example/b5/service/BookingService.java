package org.example.b5.service;

import lombok.RequiredArgsConstructor;
import org.example.b5.entity.Booking;
import org.example.b5.exception.NotFoundException;
import org.example.b5.repository.BookingRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookingService {
    private final BookingRepository bookingRepository;
    public List<Booking> findAllBookings() {
        return bookingRepository.findAll();
    }
    public Booking save(Booking booking){
        return bookingRepository.save(booking);
    }
    public Booking findBookingById(String bookingId){
        return bookingRepository.findById(bookingId).orElseThrow(()->new NotFoundException("Booking not found"));
    }
}
