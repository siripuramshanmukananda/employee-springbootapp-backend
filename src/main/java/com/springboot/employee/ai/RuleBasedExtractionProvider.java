package com.springboot.employee.ai;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Component
public class RuleBasedExtractionProvider implements ExtractionProvider {

    private static final Pattern EMAIL = Pattern.compile("([a-zA-Z0-9_.+-]+@[a-zA-Z0-9-]+\\.[a-zA-Z0-9-.]+)");
    private static final Pattern NAME = Pattern.compile("Name\\s*:\\s*([A-Za-z\\s]+)", Pattern.CASE_INSENSITIVE);

    @Override
    public ExtractionResult extract(String content) {
        Map<String, Object> fields = new HashMap<>();
        Matcher emailMatcher = EMAIL.matcher(content);
        if (emailMatcher.find()) {
            fields.put("email", emailMatcher.group(1));
        }
        Matcher nameMatcher = NAME.matcher(content);
        if (nameMatcher.find()) {
            fields.put("name", nameMatcher.group(1).trim());
        }
        String summary = "Extracted " + fields.keySet();
        return new ExtractionResult(fields, summary);
    }
}