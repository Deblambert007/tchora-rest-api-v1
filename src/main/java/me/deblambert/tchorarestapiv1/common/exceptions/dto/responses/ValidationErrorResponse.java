package me.deblambert.tchorarestapiv1.common.exceptions.dto.responses;

import java.time.LocalDateTime;
import java.util.Map;

public record ValidationErrorResponse(
        LocalDateTime timestamp,
        int status,
        String error,
        String path,
        Map<String, String> errors
) {
    public ValidationErrorResponse(int status, String error, String path, Map<String, String> errors) {
        this(LocalDateTime.now(), status, error, path, errors);
    }
}

