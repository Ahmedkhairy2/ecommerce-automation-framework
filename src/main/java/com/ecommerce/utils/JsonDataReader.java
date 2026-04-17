package com.ecommerce.utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;

public final class JsonDataReader {

    private static final ObjectMapper MAPPER = new ObjectMapper();

    private JsonDataReader() {
    }

    public static JsonNode readJson(String relativePath) {
        try {
            return MAPPER.readTree(new File(relativePath));
        } catch (IOException e) {
            throw new RuntimeException("Failed to read JSON: " + relativePath, e);
        }
    }

    public static <T> T readJsonAs(String relativePath, Class<T> clazz) {
        try {
            return MAPPER.readValue(new File(relativePath), clazz);
        } catch (IOException e) {
            throw new RuntimeException("Failed to parse JSON: " + relativePath, e);
        }
    }
}
