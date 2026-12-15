package com.aisummarizer.controller;

import com.aisummarizer.dto.SummaryRequest;
import com.aisummarizer.dto.SummaryResponse;
import com.aisummarizer.service.ScrapperService;
import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

@RestController
public class SummaryController {

    private final ScrapperService scrapperService;

    public SummaryController(ScrapperService scrapperService){
        this.scrapperService = scrapperService;
    }

    @PostMapping("/ai-summarizer")
    public SummaryResponse scrapeContent(@Valid @RequestBody SummaryRequest request) throws IOException {
        return scrapperService.scrapeContent(request);
    }
}
