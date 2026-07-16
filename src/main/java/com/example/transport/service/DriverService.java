package com.example.transport.service;

import com.example.transport.entity.Driver;
import com.example.transport.repository.DriverRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DriverService {
    private final DriverRepository repository;

    public List<Driver> getAllDrivers() {
        return repository.findAll();
    }

    public Driver createDriver(Driver driver) {
        return repository.save(driver);
    }
}
