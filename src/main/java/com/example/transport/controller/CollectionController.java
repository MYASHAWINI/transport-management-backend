package com.example.transport.controller;

import com.example.transport.entity.CollectionEntry;
import com.example.transport.service.CollectionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/collections")
@RequiredArgsConstructor
public class CollectionController {
    private final CollectionService collectionService;

    @GetMapping
    public List<CollectionEntry> getAllCollections() {
        return collectionService.getAllCollections();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CollectionEntry createCollection(@RequestBody CollectionEntry entry) {
        return collectionService.createCollection(entry);
    }
}
