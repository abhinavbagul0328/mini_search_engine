package com.project.service;

import com.project.ds.InvertedIndex;
import com.project.ds.Trie;
import com.project.util.Tokenizer;
import jakarta.annotation.PostConstruct;
import org.apache.tika.Tika;
import org.apache.tika.exception.TikaException;
import org.apache.tika.parser.AutoDetectParser;
import org.apache.tika.sax.ToHTMLContentHandler;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.parser.ParseContext;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class IndexService {

    private final InvertedIndex invertedIndex = new InvertedIndex();
    private final Trie trie = new Trie();
    private final Map<String, String> documentText = new HashMap<>();
    private final List<String> documentNames = new ArrayList<>();
    private final Tika tika = new Tika();

    @PostConstruct
    public void init() {
        Path dataFolder = Paths.get("data");
        indexFiles(dataFolder);
    }

    public void indexFiles(Path rootFolder) {
        if (!Files.exists(rootFolder)) {
            return;
        }

        try {
            Files.walk(rootFolder)
                    .filter(Files::isRegularFile)
                    .filter(this::isIndexableFile)
                    .forEach(this::indexFile);
        } catch (IOException e) {
            throw new RuntimeException("Failed to index files", e);
        }
    }

    private boolean isIndexableFile(Path file) {
        String lowerName = file.getFileName().toString().toLowerCase();
        // Exclude common binary/image files that Tika can't extract meaningful text from
        return !lowerName.endsWith(".jpg") && !lowerName.endsWith(".jpeg") && !lowerName.endsWith(".png") &&
               !lowerName.endsWith(".gif") && !lowerName.endsWith(".bmp") && !lowerName.endsWith(".ico") &&
               !lowerName.endsWith(".exe") && !lowerName.endsWith(".dll") && !lowerName.endsWith(".zip") &&
               !lowerName.endsWith(".tar") && !lowerName.endsWith(".gz") && !lowerName.endsWith(".jar");
    }

    private void indexFile(Path filePath) {
        try (InputStream stream = Files.newInputStream(filePath)) {
            String content = tika.parseToString(stream);
            String fileName = rootRelativeName(filePath);
            documentText.put(fileName, content);
            documentNames.add(fileName);

            List<String> tokens = Tokenizer.tokenize(content);
            for (int position = 0; position < tokens.size(); position++) {
                String token = tokens.get(position);
                invertedIndex.addTerm(token, fileName, position);
                trie.insert(token);
            }
        } catch (IOException | TikaException e) {
            // Skip files that can't be processed
            System.err.println("Skipping file " + filePath + ": " + e.getMessage());
        }
    }

    private String rootRelativeName(Path filePath) {
        Path root = Paths.get("data");
        return root.relativize(filePath).toString().replace("\\", "/");
    }

    public List<String> autocomplete(String prefix) {
        if (prefix == null || prefix.isBlank()) {
            return List.of();
        }
        return trie.searchPrefix(Tokenizer.normalizeToken(prefix));
    }

    public int getDocumentCount() {
        return documentNames.size();
    }

    public int getVocabularySize() {
        return invertedIndex.getVocabularySize();
    }

    public List<String> getAllDocumentNames() {
        return List.copyOf(documentNames);
    }

    public List<com.project.model.DocumentInfo> getPostingList(String token) {
        return invertedIndex.getPostingList(token);
    }

    public String getDocumentText(String fileName) {
        return documentText.getOrDefault(fileName, "");
    }

    public Path getFilePath(String fileName) {
        Path root = Paths.get("data").toAbsolutePath().normalize();
        Path file = root.resolve(fileName).normalize();
        if (!file.startsWith(root)) {
            throw new SecurityException("Invalid file path");
        }
        return file;
    }

    public String getDocumentHtml(String fileName) {
        Path file = getFilePath(fileName);
        if (!Files.exists(file)) return "";
        try (InputStream stream = Files.newInputStream(file)) {
            AutoDetectParser parser = new AutoDetectParser();
            ToHTMLContentHandler handler = new ToHTMLContentHandler();
            Metadata metadata = new Metadata();
            parser.parse(stream, handler, metadata, new ParseContext());
            return handler.toString();
        } catch (Exception e) {
            System.err.println("Error parsing HTML for " + fileName + ": " + e.getMessage());
            return "";
        }
    }
}
