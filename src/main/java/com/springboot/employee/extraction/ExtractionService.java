package com.springboot.employee.extraction;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.springboot.employee.ai.ExtractionProvider;
import com.springboot.employee.ai.ExtractionResult;
import com.springboot.employee.document.Document;
import com.springboot.employee.document.DocumentRepository;
import org.springframework.stereotype.Service;

@Service
public class ExtractionService {

    private final DocumentRepository documentRepository;
    private final ExtractionProvider extractionProvider;
    private final ExtractionRecordRepository recordRepository;
    private final ObjectMapper objectMapper;

    public ExtractionService(DocumentRepository documentRepository,
                             ExtractionProvider extractionProvider,
                             ExtractionRecordRepository recordRepository,
                             ObjectMapper objectMapper) {
        this.documentRepository = documentRepository;
        this.extractionProvider = extractionProvider;
        this.recordRepository = recordRepository;
        this.objectMapper = objectMapper;
    }

    public ExtractionRecord uploadAndExtract(String filename, String content) {
        Document doc = new Document();
        doc.setFilename(filename);
        doc.setContent(content);
        Document saved = documentRepository.save(doc);

        ExtractionResult result = extractionProvider.extract(content);
        String json;
        try {
            json = objectMapper.writeValueAsString(result);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Failed to serialize extraction result", e);
        }
        ExtractionRecord record = new ExtractionRecord();
        record.setDocumentId(saved.getId());
        record.setJson(json);
        return recordRepository.save(record);
    }
}