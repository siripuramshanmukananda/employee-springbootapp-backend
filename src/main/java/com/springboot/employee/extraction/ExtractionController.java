package com.springboot.employee.extraction;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/extraction")
public class ExtractionController {

    private final ExtractionService extractionService;
    private final ExtractionRecordRepository recordRepository;

    public ExtractionController(ExtractionService extractionService, ExtractionRecordRepository recordRepository) {
        this.extractionService = extractionService;
        this.recordRepository = recordRepository;
    }

    @PostMapping("/upload")
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    public ResponseEntity<?> upload(@RequestBody UploadRequest req) {
        ExtractionRecord record = extractionService.uploadAndExtract(req.getFilename(), req.getContent());
        return ResponseEntity.ok(Map.of("recordId", record.getId(), "documentId", record.getDocumentId()));
    }

    @GetMapping("/document/{documentId}")
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    public ResponseEntity<List<ExtractionRecord>> byDocument(@PathVariable Long documentId) {
        return ResponseEntity.ok(recordRepository.findByDocumentId(documentId));
    }

    @Data
    public static class UploadRequest {
        @NotBlank
        private String filename;
        @NotBlank
        private String content;
    }
}