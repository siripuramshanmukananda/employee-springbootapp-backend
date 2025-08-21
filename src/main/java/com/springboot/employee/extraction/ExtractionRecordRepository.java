package com.springboot.employee.extraction;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ExtractionRecordRepository extends JpaRepository<ExtractionRecord, Long> {
    List<ExtractionRecord> findByDocumentId(Long documentId);
}