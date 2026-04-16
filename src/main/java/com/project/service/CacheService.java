package com.project.service;

import com.project.ds.LRUCache;
import com.project.model.SearchResult;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CacheService {

    private final LRUCache<String, List<SearchResult>> cache = new LRUCache<>(50);

    public List<SearchResult> get(String query) {
        return cache.get(query);
    }

    public void put(String query, List<SearchResult> results) {
        cache.put(query, results);
    }

    public int size() {
        return cache.size();
    }
}
