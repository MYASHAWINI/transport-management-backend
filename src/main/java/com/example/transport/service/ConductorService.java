package com.example.transport.service;

import com.example.transport.entity.Conductor;
import com.example.transport.repository.ConductorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ConductorService {
    private final ConductorRepository repository;

    public List<Conductor> getAllConductors() {
        return repository.findAll();
    }

    public Conductor createConductor(Conductor conductor) {
        return repository.save(conductor);
    }
}
