package com.example.transport.controller.dto;

import com.example.transport.entity.Bus;
import java.util.List;

public class ImportResult {
    private int created;
    private int updated;
    private int skipped;
    private List<Bus> buses;

    public ImportResult(int created, int updated, int skipped, List<Bus> buses) {
        this.created = created;
        this.updated = updated;
        this.skipped = skipped;
        this.buses = buses;
    }

    public int getCreated() { return created; }
    public int getUpdated() { return updated; }
    public int getSkipped() { return skipped; }
    public List<Bus> getBuses() { return buses; }
}
