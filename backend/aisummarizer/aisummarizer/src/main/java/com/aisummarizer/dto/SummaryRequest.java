package com.aisummarizer.dto;

import jakarta.validation.constraints.NotBlank;

public record SummaryRequest(
        @NotBlank
        String url
) {
}
