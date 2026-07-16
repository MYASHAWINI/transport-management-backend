package com.example.transport.service;

import com.example.transport.entity.DocumentRecord;
import com.example.transport.repository.DocumentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DocumentService {
    private final DocumentRepository repository;

    public List<DocumentRecord> getAllDocuments() {
        return repository.findAll();
    }

    public DocumentRecord createDocument(DocumentRecord document) {
        return repository.save(document);
    }
}
