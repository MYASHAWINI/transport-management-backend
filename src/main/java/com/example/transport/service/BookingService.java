package com.example.transport.service;

import com.example.transport.entity.TourBooking;
import com.example.transport.repository.BookingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookingService {
    private final BookingRepository repository;

    public List<TourBooking> getAllBookings() {
        return repository.findAll();
    }

    public TourBooking createBooking(TourBooking booking) {
        return repository.save(booking);
    }
}
