package com.example.transport.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "tour_bookings")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TourBooking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String customerName;
    private String mobileNo;
    private Long busId;
    private String tourDate;
    private Double advanceAmount;
    private Double totalAmount;
    private Double balanceAmount;
    private String bookingStatus;
}
