package com.springboot.employee.reporting;

import com.springboot.employee.document.DocumentRepository;
import com.springboot.employee.extraction.ExtractionRecordRepository;
import com.springboot.employee.repository.EmployeeRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/reporting")
public class ReportingController {

    private final EmployeeRepository employeeRepository;
    private final DocumentRepository documentRepository;
    private final ExtractionRecordRepository extractionRecordRepository;

    public ReportingController(EmployeeRepository employeeRepository,
                               DocumentRepository documentRepository,
                               ExtractionRecordRepository extractionRecordRepository) {
        this.employeeRepository = employeeRepository;
        this.documentRepository = documentRepository;
        this.extractionRecordRepository = extractionRecordRepository;
    }

    @GetMapping("/counts")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> counts() {
        return ResponseEntity.ok(Map.of(
                "employees", employeeRepository.count(),
                "documents", documentRepository.count(),
                "extractions", extractionRecordRepository.count()
        ));
    }
}