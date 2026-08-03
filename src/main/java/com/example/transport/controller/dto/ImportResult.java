package com.example.transport.controller.dto;

import com.example.transport.entity.Bus;
import java.util.List;

public class ImportResult {
    private int created;
    private int updated;
    private List<Bus> buses;
    public ImportResult(int created, int updated, List<Bus> buses) {
        this.created = created;
        this.updated = updated;
        this.buses = buses;
    }

    public int getCreated() { return created; }
    public int getUpdated() { return updated; }
    public List<Bus> getBuses() { return buses; }
}
