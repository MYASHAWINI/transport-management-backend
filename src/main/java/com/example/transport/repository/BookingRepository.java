package com.example.transport.repository;

import com.example.transport.entity.TourBooking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookingRepository extends JpaRepository<TourBooking, Long> {
}
