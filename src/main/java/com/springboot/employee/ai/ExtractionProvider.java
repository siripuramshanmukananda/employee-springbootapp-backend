package com.springboot.employee.ai;

public interface ExtractionProvider {
    ExtractionResult extract(String content);
}