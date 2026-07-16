package com.example.transport.controller;

import com.example.transport.entity.DieselEntry;
import com.example.transport.service.DieselService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/diesel")
@RequiredArgsConstructor
public class DieselController {
    private final DieselService dieselService;

    @GetMapping
    public List<DieselEntry> getAllDieselEntries() {
        return dieselService.getAllDieselEntries();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public DieselEntry createDieselEntry(@RequestBody DieselEntry entry) {
        return dieselService.createDieselEntry(entry);
    }
}
