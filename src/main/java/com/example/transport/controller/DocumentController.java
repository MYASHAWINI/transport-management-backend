package com.example.transport.controller;

import com.example.transport.entity.DocumentRecord;
import com.example.transport.service.DocumentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/documents")
@RequiredArgsConstructor
public class DocumentController {
    private final DocumentService documentService;

    @GetMapping
    public List<DocumentRecord> getAllDocuments() {
        return documentService.getAllDocuments();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public DocumentRecord createDocument(@RequestBody DocumentRecord document) {
        return documentService.createDocument(document);
    }
}
