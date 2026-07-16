package com.example.transport.controller;

import com.example.transport.entity.TourBooking;
import com.example.transport.service.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
@RequiredArgsConstructor
public class BookingController {
    private final BookingService bookingService;

    @GetMapping
    public List<TourBooking> getAllBookings() {
        return bookingService.getAllBookings();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TourBooking createBooking(@RequestBody TourBooking booking) {
        return bookingService.createBooking(booking);
    }
}
