package utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.InputStream;

/**
 * This class reads test data from JSON file
 */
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
    /**
     * Gets value from JSON based on key
     */
    public static String get(String key) {
        return root.get(key).asText();
    }
}