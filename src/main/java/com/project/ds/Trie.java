package com.project.ds;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class Trie {

    private final TrieNode root = new TrieNode();

    public void insert(String word) {
        TrieNode current = root;
        for (char ch : word.toCharArray()) {
            current = current.children.computeIfAbsent(ch, c -> new TrieNode());
        }
        current.isEndOfWord = true;
    }

    public List<String> searchPrefix(String prefix) {
        List<String> results = new ArrayList<>();
        TrieNode current = root;
        for (char ch : prefix.toCharArray()) {
            current = current.children.get(ch);
            if (current == null) {
                return List.of();
            }
        }
        gatherWords(current, new StringBuilder(prefix), results);
        return results;
    }

    private void gatherWords(TrieNode node, StringBuilder prefix, List<String> results) {
        if (results.size() >= 10) {
            return;
        }
        if (node.isEndOfWord) {
            results.add(prefix.toString());
        }
        for (Map.Entry<Character, TrieNode> entry : node.children.entrySet()) {
            prefix.append(entry.getKey());
            gatherWords(entry.getValue(), prefix, results);
            prefix.deleteCharAt(prefix.length() - 1);
            if (results.size() >= 10) {
                return;
            }
        }
    }

    private static class TrieNode {
        private final Map<Character, TrieNode> children = new TreeMap<>();
        private boolean isEndOfWord;
    }
}
