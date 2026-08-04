package com.example.transport.controller;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.example.transport.entity.Bus;
import com.example.transport.repository.BusRepository;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/import")
public class ImportController {

    private final BusRepository busRepository;

    public ImportController(BusRepository busRepository) {
        this.busRepository = busRepository;
    }

    @PostMapping("/buses")
    public ResponseEntity<?> importBuses(@RequestParam("file") MultipartFile file) {
        List<Bus> saved = new ArrayList<>();
        try (InputStream is = file.getInputStream(); Workbook wb = new XSSFWorkbook(is)) {
            Sheet sheet = wb.getSheetAt(0);
            boolean first = true;
            for (Row row : sheet) {
                if (first) { first = false; continue; } // skip header
                Bus b = new Bus();
                b.setBusNumber(getString(row, 0));
                b.setEngineNumber(getString(row, 1));
                b.setRouteName(getString(row, 2));
                b.setSeatCapacity(getInt(row, 3));
                b.setStatus(getString(row, 4));
                saved.add(busRepository.save(b));
            }
            return ResponseEntity.ok(saved);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }

    private String getString(Row row, int idx) {
        if (row.getCell(idx) == null) return null;
        return row.getCell(idx).toString();
    }

    private Integer getInt(Row row, int idx) {
        try { return (int)row.getCell(idx).getNumericCellValue(); } catch (Exception e) { return null; }
    }
}
