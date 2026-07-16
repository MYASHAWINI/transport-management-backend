package com.example.transport.service;

import com.example.transport.entity.DieselEntry;
import com.example.transport.repository.DieselRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DieselService {
    private final DieselRepository repository;

    public List<DieselEntry> getAllDieselEntries() {
        return repository.findAll();
    }

    public DieselEntry createDieselEntry(DieselEntry entry) {
        return repository.save(entry);
    }
}
