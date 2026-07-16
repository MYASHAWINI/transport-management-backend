package com.example.transport.controller;

import com.example.transport.entity.Conductor;
import com.example.transport.service.ConductorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/conductors")
@RequiredArgsConstructor
public class ConductorController {
    private final ConductorService conductorService;

    @GetMapping
    public List<Conductor> getAllConductors() {
        return conductorService.getAllConductors();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Conductor createConductor(@RequestBody Conductor conductor) {
        return conductorService.createConductor(conductor);
    }
}
