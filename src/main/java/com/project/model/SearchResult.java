package com.project.model;

public class SearchResult {

    private final String fileName;
    private final double score;
    private final String snippet;

    public SearchResult(String fileName, double score, String snippet) {
        this.fileName = fileName;
        this.score = score;
        this.snippet = snippet;
    }

    public String getFileName() {
        return fileName;
    }

    public double getScore() {
        return score;
    }

    public String getSnippet() {
        return snippet;
    }
}
