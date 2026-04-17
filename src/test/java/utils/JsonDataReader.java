package utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.InputStream;

public class JsonDataReader {

    private static JsonNode root;

    static {
        try {
            InputStream stream = JsonDataReader.class.getClassLoader().getResourceAsStream("test-data.json");
            root = new ObjectMapper().readTree(stream);
        } catch (Exception e) {
            throw new RuntimeException("Failed to load test-data.json", e);
        }
    }
    public static String get(String key) {
        return root.get(key).asText();
    }
}