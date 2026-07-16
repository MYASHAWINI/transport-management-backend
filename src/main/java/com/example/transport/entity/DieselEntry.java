package com.example.transport.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "diesel_entries")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DieselEntry {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long busId;
    private Double liters;
    private Double amount;
    private String fillingDate;
}
