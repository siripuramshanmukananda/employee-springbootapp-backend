package com.springboot.employee.extraction;

import com.fasterxml.jackson.annotation.JsonRawValue;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "extractions")
@Getter
@Setter
@NoArgsConstructor
public class ExtractionRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long documentId;

    @Lob
    @Column(columnDefinition = "TEXT")
    @JsonRawValue
    private String json;
}