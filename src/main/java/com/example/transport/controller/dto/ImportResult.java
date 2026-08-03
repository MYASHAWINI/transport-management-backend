package com.example.transport.controller.dto;

import com.example.transport.entity.Bus;
import java.util.List;

public class ImportResult {
    private int created;
    private int skipped;
    private List<Bus> buses;

    public ImportResult(int created, int skipped, List<Bus> buses) {
        this.created = created;
        this.skipped = skipped;
        this.buses = buses;
    }

    public int getCreated() { return created; }
    public int getSkipped() { return skipped; }
    public List<Bus> getBuses() { return buses; }
}
