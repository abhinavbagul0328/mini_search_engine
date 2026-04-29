package com.project.controller;

import com.project.model.SearchResult;
import com.project.service.IndexService;
import com.project.service.SearchService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;

import java.nio.file.Files;
import java.nio.file.Path;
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

    @GetMapping(value = "/file", produces = "text/plain; charset=utf-8")
    public String getFile(@RequestParam(name = "name") String fileName) {
        return indexService.getDocumentText(fileName);
    }

    @GetMapping(value = "/file/raw")
    public ResponseEntity<Resource> getRawFile(@RequestParam(name = "name") String fileName) {
        Path file = indexService.getFilePath(fileName);
        if (!Files.exists(file)) {
            return ResponseEntity.notFound().build();
        }
        Resource resource = new FileSystemResource(file);
        String contentType = null;
        try {
            contentType = Files.probeContentType(file);
        } catch (java.io.IOException e) {}
        if (contentType == null) {
            contentType = "application/octet-stream";
        }
        return ResponseEntity.ok()
                .contentType(org.springframework.http.MediaType.parseMediaType(contentType))
                .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + file.getFileName().toString() + "\"")
                .body(resource);
    }

    @GetMapping(value = "/file/html", produces = "text/html; charset=utf-8")
    public String getFileHtml(@RequestParam(name = "name") String fileName) {
        return indexService.getDocumentHtml(fileName);
    }
}
