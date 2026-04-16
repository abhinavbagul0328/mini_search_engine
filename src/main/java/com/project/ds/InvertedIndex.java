package com.project.ds;

import com.project.model.DocumentInfo;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class InvertedIndex {

    private final Map<String, Map<String, DocumentInfo>> index = new HashMap<>();

    public void addTerm(String term, String fileName, int position) {
        index.computeIfAbsent(term, key -> new HashMap<>())
                .computeIfAbsent(fileName, DocumentInfo::new)
                .addPosition(position);
    }

    public List<DocumentInfo> getPostingList(String term) {
        Map<String, DocumentInfo> posting = index.get(term);
        if (posting == null) {
            return List.of();
        }
        return new ArrayList<>(posting.values());
    }

    public int getVocabularySize() {
        return index.size();
    }
}
