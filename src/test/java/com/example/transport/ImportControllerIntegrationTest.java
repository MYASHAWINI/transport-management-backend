package com.example.transport;

import com.example.transport.repository.BusRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.web.servlet.MockMvc;

import java.io.ByteArrayOutputStream;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.multipart;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class ImportControllerIntegrationTest {

    @Autowired
    MockMvc mockMvc;

    @Autowired
    BusRepository busRepository;

    @Test
    void importBuses() throws Exception {
        // create a simple xlsx in memory
        try (org.apache.poi.xssf.usermodel.XSSFWorkbook wb = new org.apache.poi.xssf.usermodel.XSSFWorkbook()) {
            var s = wb.createSheet();
            var header = s.createRow(0);
            header.createCell(0).setCellValue("busNumber");
            header.createCell(1).setCellValue("engineNumber");
            header.createCell(2).setCellValue("routeName");
            header.createCell(3).setCellValue("seatCapacity");
            header.createCell(4).setCellValue("status");
            var r = s.createRow(1);
            r.createCell(0).setCellValue("TEST-BUS-1");
            r.createCell(1).setCellValue("ENG-TEST");
            r.createCell(2).setCellValue("Route Test");
            r.createCell(3).setCellValue(30);
            r.createCell(4).setCellValue("ACTIVE");

            try (ByteArrayOutputStream bos = new ByteArrayOutputStream()) {
                wb.write(bos);
                MockMultipartFile file = new MockMultipartFile("file", "test.xlsx", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet", bos.toByteArray());
                mockMvc.perform(multipart("/api/import/buses").file(file).contentType(MediaType.MULTIPART_FORM_DATA))
                        .andExpect(status().isOk());
            }
        }
    }
}
