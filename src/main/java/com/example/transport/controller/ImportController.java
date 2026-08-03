package com.example.transport.controller;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.example.transport.entity.Bus;
import com.example.transport.repository.BusRepository;
import com.example.transport.controller.dto.ImportResult;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/import")
public class ImportController {

    private final BusRepository busRepository;
    private final Logger log = LoggerFactory.getLogger(ImportController.class);

    public ImportController(BusRepository busRepository) {
        this.busRepository = busRepository;
    }

    @PostMapping("/buses")
    @Transactional
    public ResponseEntity<?> importBuses(@RequestParam("file") MultipartFile file,
                                         @RequestParam(value = "mode", defaultValue = "overwrite") String mode) {
        if (file == null || file.isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("file is required");
        }
        String filename = file.getOriginalFilename();
        if (filename == null || !(filename.endsWith(".xlsx") || filename.endsWith(".xls"))) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("unsupported file type, expected .xlsx or .xls");
        }

        List<Bus> saved = new ArrayList<>();
        int updated = 0;
        int skipped = 0;
        try (InputStream is = file.getInputStream(); Workbook wb = new XSSFWorkbook(is)) {
            Sheet sheet = wb.getSheetAt(0);
            boolean first = true;
            for (Row row : sheet) {
                if (first) { first = false; continue; } // skip header
                if (row == null) continue;
                String busNumber = getString(row, 0);
                if (busNumber == null || busNumber.isBlank()) {
                    log.info("Skipping empty row or missing busNumber at row {}", row.getRowNum()+1);
                    continue;
                }
                // update existing by busNumber or create new
                java.util.Optional<Bus> existing = busRepository.findByBusNumber(busNumber.trim());
                Bus b;
                if (existing.isPresent()) {
                    if ("skip".equalsIgnoreCase(mode)) {
                        skipped++;
                        continue;
                    }
                    b = existing.get();
                    b.setEngineNumber(getString(row, 1));
                    b.setRouteName(getString(row, 2));
                    Integer seats = getInt(row, 3);
                    if (seats != null) b.setSeatCapacity(seats);
                    b.setStatus(getString(row, 4));
                    updated++;
                } else {
                    b = new Bus();
                    b.setBusNumber(busNumber.trim());
                    b.setEngineNumber(getString(row, 1));
                    b.setRouteName(getString(row, 2));
                    Integer seats = getInt(row, 3);
                    if (seats != null) b.setSeatCapacity(seats);
                    b.setStatus(getString(row, 4));
                }
                saved.add(busRepository.save(b));
            }
            // created = total saved - updated
            int created = saved.size() - updated;
            return ResponseEntity.ok(new ImportResult(created, updated, skipped, saved));
        } catch (Exception e) {
            log.error("Failed to import buses", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("import failed: " + e.getMessage());
        }
    }

    private String getString(Row row, int idx) {
        try {
            if (row.getCell(idx) == null) return null;
            return row.getCell(idx).toString();
        } catch (Exception e) {
            return null;
        }
    }

    private Integer getInt(Row row, int idx) {
        try {
            if (row.getCell(idx) == null) return null;
            double v = row.getCell(idx).getNumericCellValue();
            return (int) v;
        } catch (Exception e) {
            try {
                String s = getString(row, idx);
                if (s == null || s.isBlank()) return null;
                return Integer.parseInt(s.replaceAll("\\.0$", ""));
            } catch (Exception ex) {
                return null;
            }
        }
    }
}
