package com.project.util;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Tokenizer {

    public static List<String> tokenize(String text) {
        if (text == null) {
            return List.of();
        }
        return Arrays.stream(text.toLowerCase().split("\\W+"))
                .filter(token -> !token.isBlank())
                .collect(Collectors.toList());
    }

    public static String normalizeToken(String token) {
        if (token == null) {
            return "";
        }
        return token.toLowerCase().replaceAll("[^a-z0-9]+", "").trim();
    }
}
