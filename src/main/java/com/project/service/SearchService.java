package com.project.service;

import com.project.model.DocumentInfo;
import com.project.model.SearchResult;
import com.project.util.Tokenizer;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

@Service
public class SearchService {

    private final IndexService indexService;
    private final CacheService cacheService;
    private final Set<String> stopWords = Set.of("the", "is", "in", "at", "of", "a", "and", "to", "for", "with", "on", "an", "by");

    public SearchService(IndexService indexService, CacheService cacheService) {
        this.indexService = indexService;
        this.cacheService = cacheService;
    }

    public List<SearchResult> search(String query) {
        if (query == null || query.isBlank()) {
            return List.of();
        }

        String cacheKey = query.trim().toLowerCase();
        List<SearchResult> cached = cacheService.get(cacheKey);
        if (cached != null) {
            return cached;
        }

        List<String> queryTokens = Tokenizer.tokenize(query).stream()
                .filter(token -> !stopWords.contains(token))
                .toList();

        if (queryTokens.isEmpty()) {
            return List.of();
        }

        int totalDocs = indexService.getDocumentCount();
        Map<String, Double> scoreMap = new HashMap<>();

        for (String token : queryTokens) {
            List<DocumentInfo> postingList = indexService.getPostingList(token);
            if (postingList.isEmpty()) {
                continue;
            }
            double df = postingList.size();
            double idf = Math.log((double) totalDocs / Math.max(1.0, df));

            for (DocumentInfo documentInfo : postingList) {
                double tf = documentInfo.getFrequency();
                scoreMap.merge(documentInfo.getFileName(), tf * idf, Double::sum);
            }
        }

        List<SearchResult> results = scoreMap.entrySet().stream()
                .sorted(Map.Entry.<String, Double>comparingByValue(Comparator.reverseOrder()))
                .limit(20)
                .map(entry -> {
                    String fileName = entry.getKey();
                    double score = entry.getValue();
                    String snippet = makeSnippet(fileName, queryTokens);
                    return new SearchResult(fileName, score, snippet);
                })
                .toList();

        cacheService.put(cacheKey, results);
        return results;
    }

    private String makeSnippet(String fileName, List<String> tokens) {
        String content = indexService.getDocumentText(fileName);
        String lowerContent = content.toLowerCase();
        for (String token : tokens) {
            int index = lowerContent.indexOf(token.toLowerCase());
            if (index >= 0) {
                int start = Math.max(0, index - 40);
                int end = Math.min(content.length(), index + token.length() + 40);
                return "..." + content.substring(start, end).replaceAll("\n", " ") + "...";
            }
        }
        return content.lines().findFirst().orElse("");
    }

    public int getCacheSize() {
        return cacheService.size();
    }
}
