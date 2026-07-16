package com.example.transport.service;

import com.example.transport.entity.CollectionEntry;
import com.example.transport.repository.CollectionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CollectionService {
    private final CollectionRepository repository;

    public List<CollectionEntry> getAllCollections() {
        return repository.findAll();
    }

    public CollectionEntry createCollection(CollectionEntry entry) {
        return repository.save(entry);
    }
}
