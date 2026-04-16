package com.project.controller;

import com.project.model.SearchResult;
import com.project.service.IndexService;
import com.project.service.SearchService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class SearchController {

    private final SearchService searchService;
    private final IndexService indexService;

    public SearchController(SearchService searchService, IndexService indexService) {
        this.searchService = searchService;
        this.indexService = indexService;
    }

    @GetMapping("/search")
    public List<SearchResult> search(@RequestParam(name = "q", defaultValue = "") String query) {
        return searchService.search(query);
    }

    @GetMapping("/autocomplete")
    public List<String> autocomplete(@RequestParam(name = "prefix", defaultValue = "") String prefix) {
        return indexService.autocomplete(prefix);
    }

    @GetMapping("/stats")
    public Map<String, Object> stats() {
        return Map.of(
                "documents", indexService.getDocumentCount(),
                "terms", indexService.getVocabularySize(),
                "cacheSize", searchService.getCacheSize()
        );
    }
}
