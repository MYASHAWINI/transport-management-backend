package com.example.transport.service;

import com.example.transport.entity.Bus;
import com.example.transport.repository.BusRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BusService {
    private final BusRepository repository;

    public BusService(BusRepository repository) {
        this.repository = repository;
    }

    public List<Bus> getAllBuses() {
        return repository.findAll();
    }

    public Bus createBus(Bus bus) {
        return repository.save(bus);
    }

    public Bus updateBus(Long id, Bus bus) {
        bus.setId(id);
        return repository.save(bus);
    }

    public void deleteBus(Long id) {
        repository.deleteById(id);
    }
}
