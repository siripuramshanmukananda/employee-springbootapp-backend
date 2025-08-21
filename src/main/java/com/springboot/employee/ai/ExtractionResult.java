package com.springboot.employee.ai;

import java.util.Map;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ExtractionResult {
    private Map<String, Object> fields;
    private String summary;
}