package com.aisummarizer.service;

import com.aisummarizer.dto.SummaryRequest;
import com.aisummarizer.dto.SummaryResponse;
import org.jsoup.select.Elements;
import org.springframework.stereotype.Service;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;

@Service
public class ScrapperService {

    private final GeminiService geminiService;

    public ScrapperService(GeminiService geminiService){
        this.geminiService = geminiService;
    }
    public SummaryResponse scrapeContent(SummaryRequest request) throws IOException{
        validateUrl(request.url());
        Document doc = Jsoup.connect(request.url()).get();
        Elements unwantedElements = doc.select("script, style, nav, footer, header");
        unwantedElements.remove();
        String content = doc.body().text();
        if(content.isBlank()){
            throw new IllegalArgumentException("Please a provide a valid url");
        }
        String summary = geminiService.summarize(content);
        return new SummaryResponse(summary);
    }
    private void validateUrl(String url) {

        try {
            URI uri = new URI(url);

            String scheme = uri.getScheme();

            if (scheme == null ||
                    (!scheme.equalsIgnoreCase("http") &&
                            !scheme.equalsIgnoreCase("https"))) {
                throw new IllegalArgumentException("Only HTTP and HTTPS URLs are allowed.");
            }

            if (uri.getHost() == null) {
                throw new IllegalArgumentException("Please provide a valid URL.");
            }

        } catch (URISyntaxException e) {
            throw new IllegalArgumentException("Please provide a valid URL.");
        }
    }
}
