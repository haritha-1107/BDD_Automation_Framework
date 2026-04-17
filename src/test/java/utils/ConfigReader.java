package utils;

import java.io.InputStream;
import java.util.Properties;

/**
 * This class reads configuration properties
 */
public class ConfigReader {

    static Properties prop;

    static {
        try {
            prop = new Properties();
            InputStream input =
                    ConfigReader.class.getClassLoader()
                            .getResourceAsStream("config.properties");

            prop.load(input);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Gets value from config file based on key
     */
    public static String get(String key) {
        return prop.getProperty(key);
    }
}